package Persistencia;

import Modelos.*;
import com.google.gson.*;
import sun.misc.Unsafe;

import java.io.BufferedWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Map;

/**
 * Persistencia en JSON que conserva las relaciones entre objetos.
 *
 * Formato: cada objeto del modelo se escribe UNA sola vez en la lista "objetos"
 * con un identificador ("$id"), su clase ("$tipo") y sus campos. Cuando un campo
 * apunta a otro objeto (por ejemplo miCliente, miTrayecto, miHabitacion...) se
 * escribe {"$ref": id}. Al cargar se crean primero todas las instancias y luego
 * se enlazan las referencias, de modo que el grafo queda igual que antes de guardar
 * (incluidas las referencias circulares).
 *
 * Tambien sabe leer el formato antiguo (sin "objetos") para no perder datos viejos.
 */
public class AlmacenamientoJSON implements Almacenamiento {

    private static final String ARCHIVO = "agencia.json";
    private static final String TEMPORAL = "agencia.json.tmp";
    private static final String FORMATO = "grafo-v1";

    // ------------------------------------------------------------------ guardar

    @Override
    public void guardar(Agencia laAgencia) throws Exception {
        JsonObject documento = new Serializador().serializar(laAgencia);
        Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

        Path temporal = Paths.get(TEMPORAL);
        try (BufferedWriter archivo = Files.newBufferedWriter(temporal, StandardCharsets.UTF_8)) {
            gson.toJson(documento, archivo);
        } catch (Throwable e) {
            Files.deleteIfExists(temporal);
            throw e;
        }
        Files.move(temporal, Paths.get(ARCHIVO), StandardCopyOption.REPLACE_EXISTING);
    }

    // ------------------------------------------------------------------- cargar

    @Override
    public Agencia cargar() throws Exception {
        String texto = Files.readString(Paths.get(ARCHIVO), StandardCharsets.UTF_8);
        JsonObject documento = new JsonParser().parse(texto).getAsJsonObject();

        if (documento.has("objetos") && documento.has("raiz")) {
            return new Deserializador().deserializar(documento);
        }

        // Formato antiguo: se carga como antes y se reconstruyen las referencias que se puedan.
        Agencia laAgencia = crearGsonAntiguo().fromJson(texto, Agencia.class);
        if (laAgencia != null) {
            laAgencia.reconstruirReferencias();
        }
        return laAgencia;
    }

    // ----------------------------------------------------------------- utilidades

    private static boolean esValorSimple(Object v) {
        return v instanceof String || v instanceof Number || v instanceof Boolean
                || v instanceof Character || v instanceof LocalDateTime;
    }

    private static LinkedList<Field> camposDe(Class<?> clase) {
        // Primero los de la clase padre, luego los de la hija.
        LinkedList<Class<?>> jerarquia = new LinkedList<>();
        for (Class<?> c = clase; c != null && c != Object.class; c = c.getSuperclass()) {
            jerarquia.addFirst(c);
        }
        LinkedList<Field> campos = new LinkedList<>();
        for (Class<?> c : jerarquia) {
            for (Field f : c.getDeclaredFields()) {
                int m = f.getModifiers();
                if (Modifier.isStatic(m) || Modifier.isTransient(m) || f.isSynthetic()) {
                    continue;
                }
                f.setAccessible(true);
                campos.add(f);
            }
        }
        return campos;
    }

    // ------------------------------------------------------------- serializacion

    private static class Serializador {
        private final IdentityHashMap<Object, Integer> ids = new IdentityHashMap<>();
        private final ArrayDeque<Object> pendientes = new ArrayDeque<>();
        private int siguiente = 1;

        JsonObject serializar(Agencia laAgencia) throws IllegalAccessException {
            int idRaiz = idDe(laAgencia);
            JsonArray objetos = new JsonArray();

            while (!pendientes.isEmpty()) {
                Object actual = pendientes.poll();
                JsonObject entrada = new JsonObject();
                entrada.addProperty("$id", ids.get(actual));
                entrada.addProperty("$tipo", actual.getClass().getName());

                JsonObject campos = new JsonObject();
                for (Field f : camposDe(actual.getClass())) {
                    campos.add(f.getName(), codificar(f.get(actual)));
                }
                entrada.add("campos", campos);
                objetos.add(entrada);
            }

            JsonObject documento = new JsonObject();
            documento.addProperty("formato", FORMATO);
            documento.addProperty("raiz", idRaiz);
            documento.add("objetos", objetos);
            return documento;
        }

        private int idDe(Object objeto) {
            Integer id = ids.get(objeto);
            if (id == null) {
                id = siguiente++;
                ids.put(objeto, id);
                pendientes.add(objeto);
            }
            return id;
        }

        private JsonElement codificar(Object valor) {
            if (valor == null) {
                return JsonNull.INSTANCE;
            }
            if (valor instanceof LocalDateTime) {
                return new JsonPrimitive(((LocalDateTime) valor).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            }
            if (valor instanceof String) {
                return new JsonPrimitive((String) valor);
            }
            if (valor instanceof Number) {
                return new JsonPrimitive((Number) valor);
            }
            if (valor instanceof Boolean) {
                return new JsonPrimitive((Boolean) valor);
            }
            if (valor instanceof Character) {
                return new JsonPrimitive((Character) valor);
            }
            if (valor instanceof Collection) {
                JsonArray arreglo = new JsonArray();
                for (Object elemento : (Collection<?>) valor) {
                    arreglo.add(codificar(elemento));
                }
                return arreglo;
            }
            JsonObject referencia = new JsonObject();
            referencia.addProperty("$ref", idDe(valor));
            return referencia;
        }
    }

    // ----------------------------------------------------------- deserializacion

    private static class Deserializador {
        private final Map<Integer, Object> instancias = new HashMap<>();

        Agencia deserializar(JsonObject documento) throws Exception {
            JsonArray objetos = documento.getAsJsonArray("objetos");

            // Paso 1: crear todas las instancias vacias para poder enlazarlas despues.
            Unsafe unsafe = obtenerUnsafe();
            for (JsonElement e : objetos) {
                JsonObject entrada = e.getAsJsonObject();
                Class<?> clase = Class.forName(entrada.get("$tipo").getAsString());
                instancias.put(entrada.get("$id").getAsInt(), unsafe.allocateInstance(clase));
            }

            // Paso 2: asignar los campos; las referencias se resuelven con el mapa de instancias.
            for (JsonElement e : objetos) {
                JsonObject entrada = e.getAsJsonObject();
                Object objeto = instancias.get(entrada.get("$id").getAsInt());
                JsonObject campos = entrada.getAsJsonObject("campos");
                for (Field f : camposDe(objeto.getClass())) {
                    if (campos.has(f.getName())) {
                        asignar(f, objeto, campos.get(f.getName()));
                    }
                }
            }
            return (Agencia) instancias.get(documento.get("raiz").getAsInt());
        }

        private static Unsafe obtenerUnsafe() throws Exception {
            Field campo = Unsafe.class.getDeclaredField("theUnsafe");
            campo.setAccessible(true);
            return (Unsafe) campo.get(null);
        }

        private void asignar(Field f, Object objeto, JsonElement valor) throws IllegalAccessException {
            Class<?> tipo = f.getType();
            if (valor == null || valor.isJsonNull()) {
                if (!tipo.isPrimitive()) {
                    f.set(objeto, null);
                }
                return;
            }
            if (tipo == int.class || tipo == Integer.class) {
                f.set(objeto, valor.getAsInt());
            } else if (tipo == long.class || tipo == Long.class) {
                f.set(objeto, valor.getAsLong());
            } else if (tipo == double.class || tipo == Double.class) {
                f.set(objeto, valor.getAsDouble());
            } else if (tipo == float.class || tipo == Float.class) {
                f.set(objeto, valor.getAsFloat());
            } else if (tipo == boolean.class || tipo == Boolean.class) {
                f.set(objeto, valor.getAsBoolean());
            } else if (tipo == String.class) {
                f.set(objeto, valor.getAsString());
            } else if (tipo == LocalDateTime.class) {
                f.set(objeto, LocalDateTime.parse(valor.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            } else if (Collection.class.isAssignableFrom(tipo)) {
                LinkedList<Object> lista = new LinkedList<>();
                for (JsonElement elemento : valor.getAsJsonArray()) {
                    lista.add(resolver(elemento));
                }
                f.set(objeto, lista);
            } else {
                f.set(objeto, resolver(valor));
            }
        }

        private Object resolver(JsonElement elemento) {
            if (elemento == null || elemento.isJsonNull()) {
                return null;
            }
            if (elemento.isJsonObject()) {
                return instancias.get(elemento.getAsJsonObject().get("$ref").getAsInt());
            }
            JsonPrimitive p = elemento.getAsJsonPrimitive();
            if (p.isBoolean()) return p.getAsBoolean();
            if (p.isNumber()) return p.getAsNumber();
            return p.getAsString();
        }
    }

    // --------------------------------------------------------- formato antiguo

    private static final java.util.Set<String> REFERENCIAS_INVERSAS = java.util.Set.of(
            "miHotel", "miMunicipio", "miMunicipioOrigen", "miMunicipioDestino",
            "miAerolinea", "miVehiculo", "miTrayecto", "miServicioTransporte",
            "miPlan", "miActividadTuristica", "miGuia", "miViaje", "miCliente",
            "miItinerarioTransporte", "miHabitacion"
    );

    private Gson crearGsonAntiguo() {
        ExclusionStrategy estrategia = new ExclusionStrategy() {
            @Override
            public boolean shouldSkipField(FieldAttributes f) {
                return REFERENCIAS_INVERSAS.contains(f.getName());
            }

            @Override
            public boolean shouldSkipClass(Class<?> clazz) {
                return false;
            }
        };

        JsonDeserializer<LocalDateTime> fecha = (JsonElement json, Type t, JsonDeserializationContext c) ->
                json == null || json.isJsonNull() ? null
                        : LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        JsonDeserializer<Usuario> usuario = (JsonElement json, Type t, JsonDeserializationContext c) -> {
            JsonObject obj = json.getAsJsonObject();
            if (obj.has("especialidad") || obj.has("idiomas")) {
                return c.deserialize(json, Guia.class);
            }
            return c.deserialize(json, Cliente.class);
        };

        JsonDeserializer<Vehiculo> vehiculo = (JsonElement json, Type t, JsonDeserializationContext c) -> {
            JsonObject obj = json.getAsJsonObject();
            if (obj.has("marca")) {
                return c.deserialize(json, Carro.class);
            }
            return c.deserialize(json, Aeronave.class);
        };

        return new GsonBuilder()
                .addSerializationExclusionStrategy(estrategia)
                .registerTypeAdapter(LocalDateTime.class, fecha)
                .registerTypeAdapter(Usuario.class, usuario)
                .registerTypeAdapter(Vehiculo.class, vehiculo)
                .create();
    }
}
