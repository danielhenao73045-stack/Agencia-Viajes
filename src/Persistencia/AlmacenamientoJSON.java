package Persistencia;

import Modelos.*;
import com.google.gson.*;

import java.io.BufferedWriter;
import java.lang.reflect.Constructor;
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
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;

public class AlmacenamientoJSON implements Almacenamiento {

    private String archivo = "agencia.json";
    private String temporal = "agencia.json.tmp";
    private String formato = "lista-objetos-v1";

    @Override
    public void guardar(Agencia laAgencia) throws Exception {
        Gson gson = this.crearGsonLegible();

        Path rutaTemporal = Paths.get(this.temporal);
        try {
            BufferedWriter writer = Files.newBufferedWriter(rutaTemporal, StandardCharsets.UTF_8);
            try {
                gson.toJson(laAgencia, writer);
            } finally {
                writer.close();
            }
        } catch (Exception | StackOverflowError e) {
            Files.deleteIfExists(rutaTemporal);
            throw e;
        }
        Files.move(rutaTemporal, Paths.get(this.archivo), StandardCopyOption.REPLACE_EXISTING);
    }

    @Override
    public Agencia cargar() throws Exception {
        String texto = Files.readString(Paths.get(this.archivo), StandardCharsets.UTF_8);
        JsonParser parser = new JsonParser();
        JsonElement raizElemento = parser.parse(texto);
        JsonObject documento = raizElemento.getAsJsonObject();

        if (documento.has("objetos") && documento.has("raiz")) {
            return this.deserializarAgencia(documento);
        }

        Agencia laAgencia = this.crearGsonSimple().fromJson(texto, Agencia.class);
        if (laAgencia != null) {
            laAgencia.reconstruirReferencias();
        }
        return laAgencia;
    }

    private LinkedList<Field> obtenerCampos(Class<?> clase) {
        LinkedList<Class<?>> clases = new LinkedList<Class<?>>();
        Class<?> actual = clase;
        while (actual != null && actual != Object.class) {
            clases.addFirst(actual);
            actual = actual.getSuperclass();
        }

        LinkedList<Field> campos = new LinkedList<Field>();
        for (Class<?> c : clases) {
            for (Field f : c.getDeclaredFields()) {
                int modificadores = f.getModifiers();
                if (!Modifier.isStatic(modificadores) && !Modifier.isTransient(modificadores) && !f.isSynthetic()) {
                    f.setAccessible(true);
                    campos.add(f);
                }
            }
        }
        return campos;
    }

    private int obtenerId(Object objeto, HashMap<Integer, Object> registrados, LinkedList<Object> cola) {
        for (Integer idExistente : registrados.keySet()) {
            if (registrados.get(idExistente) == objeto) {
                return idExistente;
            }
        }
        int nuevoId = registrados.size() + 1;
        registrados.put(nuevoId, objeto);
        cola.add(objeto);
        return nuevoId;
    }

    private JsonObject serializarAgencia(Agencia laAgencia) throws Exception {
        HashMap<Integer, Object> registrados = new HashMap<Integer, Object>();
        LinkedList<Object> cola = new LinkedList<Object>();
        int idRaiz = this.obtenerId(laAgencia, registrados, cola);

        JsonArray listaObjetos = new JsonArray();
        while (!cola.isEmpty()) {
            Object actual = cola.removeFirst();
            int idActual = this.obtenerId(actual, registrados, cola);

            JsonObject item = new JsonObject();
            item.addProperty("id", idActual);
            item.addProperty("tipo", actual.getClass().getName());

            JsonObject datosCampos = new JsonObject();
            for (Field campo : this.obtenerCampos(actual.getClass())) {
                Object valor = campo.get(actual);
                datosCampos.add(campo.getName(), this.codificarValor(valor, registrados, cola));
            }
            item.add("campos", datosCampos);
            listaObjetos.add(item);
        }

        JsonObject documento = new JsonObject();
        documento.addProperty("formato", this.formato);
        documento.addProperty("raiz", idRaiz);
        documento.add("objetos", listaObjetos);
        return documento;
    }

    private JsonElement codificarValor(Object valor, HashMap<Integer, Object> registrados, LinkedList<Object> cola) {
        if (valor == null) {
            return JsonNull.INSTANCE;
        }
        if (valor instanceof LocalDateTime) {
            LocalDateTime fecha = (LocalDateTime) valor;
            return new JsonPrimitive(fecha.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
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
            Collection<?> coleccion = (Collection<?>) valor;
            for (Object elemento : coleccion) {
                arreglo.add(this.codificarValor(elemento, registrados, cola));
            }
            return arreglo;
        }
        JsonObject referencia = new JsonObject();
        referencia.addProperty("ref", this.obtenerId(valor, registrados, cola));
        return referencia;
    }

    private Object crearInstanciaVacia(Class<?> clase) throws Exception {
        Constructor<?> constructor = clase.getDeclaredConstructor();
        constructor.setAccessible(true);
        return constructor.newInstance();
    }

    private Agencia deserializarAgencia(JsonObject documento) throws Exception {
        JsonArray listaObjetos = documento.getAsJsonArray("objetos");
        HashMap<Integer, Object> instancias = new HashMap<Integer, Object>();

        for (JsonElement elemento : listaObjetos) {
            JsonObject item = elemento.getAsJsonObject();
            int id = item.get("id").getAsInt();
            String nombreClase = item.get("tipo").getAsString();
            Class<?> clase = Class.forName(nombreClase);
            instancias.put(id, this.crearInstanciaVacia(clase));
        }

        for (JsonElement elemento : listaObjetos) {
            JsonObject item = elemento.getAsJsonObject();
            int id = item.get("id").getAsInt();
            Object objeto = instancias.get(id);
            JsonObject datosCampos = item.getAsJsonObject("campos");

            for (Field campo : this.obtenerCampos(objeto.getClass())) {
                if (datosCampos.has(campo.getName())) {
                    this.asignarCampo(campo, objeto, datosCampos.get(campo.getName()), instancias);
                }
            }
        }

        int idRaiz = documento.get("raiz").getAsInt();
        return (Agencia) instancias.get(idRaiz);
    }

    private void asignarCampo(Field campo, Object objeto, JsonElement valor, HashMap<Integer, Object> instancias) throws Exception {
        Class<?> tipo = campo.getType();
        if (valor == null || valor.isJsonNull()) {
            if (!tipo.isPrimitive()) {
                campo.set(objeto, null);
            }
            return;
        }

        if (tipo == int.class || tipo == Integer.class) {
            campo.set(objeto, valor.getAsInt());
        } else if (tipo == long.class || tipo == Long.class) {
            campo.set(objeto, valor.getAsLong());
        } else if (tipo == double.class || tipo == Double.class) {
            campo.set(objeto, valor.getAsDouble());
        } else if (tipo == float.class || tipo == Float.class) {
            campo.set(objeto, valor.getAsFloat());
        } else if (tipo == boolean.class || tipo == Boolean.class) {
            campo.set(objeto, valor.getAsBoolean());
        } else if (tipo == String.class) {
            campo.set(objeto, valor.getAsString());
        } else if (tipo == LocalDateTime.class) {
            campo.set(objeto, LocalDateTime.parse(valor.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        } else if (Collection.class.isAssignableFrom(tipo)) {
            LinkedList<Object> lista = new LinkedList<Object>();
            for (JsonElement elemento : valor.getAsJsonArray()) {
                lista.add(this.resolverElemento(elemento, instancias));
            }
            campo.set(objeto, lista);
        } else {
            campo.set(objeto, this.resolverElemento(valor, instancias));
        }
    }

    private Object resolverElemento(JsonElement elemento, HashMap<Integer, Object> instancias) {
        if (elemento == null || elemento.isJsonNull()) {
            return null;
        }
        if (elemento.isJsonObject()) {
            JsonObject obj = elemento.getAsJsonObject();
            if (obj.has("ref")) {
                return instancias.get(obj.get("ref").getAsInt());
            }
            if (obj.has("$ref")) {
                return instancias.get(obj.get("$ref").getAsInt());
            }
        }
        JsonPrimitive primitivo = elemento.getAsJsonPrimitive();
        if (primitivo.isBoolean()) {
            return primitivo.getAsBoolean();
        }
        if (primitivo.isNumber()) {
            return primitivo.getAsNumber();
        }
        return primitivo.getAsString();
    }

    private boolean esReferenciaInversa(String nombreCampo) {
        LinkedList<String> inversas = new LinkedList<String>();
        inversesAdd(inversas);
        for (String nombre : inversas) {
            if (nombre.equals(nombreCampo)) {
                return true;
            }
        }
        return false;
    }

    private void inversesAdd(LinkedList<String> lista) {
        lista.add("miHotel");
        lista.add("miMunicipio");
        lista.add("miMunicipioOrigen");
        lista.add("miMunicipioDestino");
        lista.add("miAerolinea");
        lista.add("miVehiculo");
        lista.add("miTrayecto");
        lista.add("miServicioTransporte");
        lista.add("miPlan");
        lista.add("miActividadTuristica");
        lista.add("miGuia");
        lista.add("miViaje");
        lista.add("miCliente");
        lista.add("miItinerarioTransporte");
        lista.add("miHabitacion");
    }

    private Gson crearGsonSimple() {
        ExclusionStrategy estrategia = new ExclusionStrategy() {
            @Override
            public boolean shouldSkipField(FieldAttributes f) {
                return esReferenciaInversa(f.getName());
            }

            @Override
            public boolean shouldSkipClass(Class<?> clazz) {
                return false;
            }
        };

        JsonDeserializer<LocalDateTime> adaptadorFecha = new JsonDeserializer<LocalDateTime>() {
            @Override
            public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
                if (json == null || json.isJsonNull()) {
                    return null;
                }
                return LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            }
        };

        JsonDeserializer<Usuario> adaptadorUsuario = new JsonDeserializer<Usuario>() {
            @Override
            public Usuario deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
                JsonObject obj = json.getAsJsonObject();
                if (obj.has("especialidad") || obj.has("idiomas")) {
                    return context.deserialize(json, Guia.class);
                }
                return context.deserialize(json, Cliente.class);
            }
        };

        JsonDeserializer<Vehiculo> adaptadorVehiculo = new JsonDeserializer<Vehiculo>() {
            @Override
            public Vehiculo deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
                JsonObject obj = json.getAsJsonObject();
                if (obj.has("marca")) {
                    return context.deserialize(json, Carro.class);
                }
                return context.deserialize(json, Aeronave.class);
            }
        };

        return new GsonBuilder()
                .addSerializationExclusionStrategy(estrategia)
                .registerTypeAdapter(LocalDateTime.class, adaptadorFecha)
                .registerTypeAdapter(Usuario.class, adaptadorUsuario)
                .registerTypeAdapter(Vehiculo.class, adaptadorVehiculo)
                .create();
    }

    // Mismo Gson de crearGsonSimple() (misma estrategia de exclusion), con salida ordenada
    // y fechas en formato ISO. Es el que escribe agencia.json; cargar() ya sabe leerlo.
    private Gson crearGsonLegible() {
        ExclusionStrategy estrategia = new ExclusionStrategy() {
            @Override
            public boolean shouldSkipField(FieldAttributes f) {
                return esReferenciaInversa(f.getName());
            }

            @Override
            public boolean shouldSkipClass(Class<?> clazz) {
                return false;
            }
        };

        JsonSerializer<LocalDateTime> serializadorFecha = new JsonSerializer<LocalDateTime>() {
            @Override
            public JsonElement serialize(LocalDateTime fecha, Type typeOfSrc, JsonSerializationContext context) {
                if (fecha == null) {
                    return JsonNull.INSTANCE;
                }
                return new JsonPrimitive(fecha.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            }
        };

        return new GsonBuilder()
                .setPrettyPrinting()
                .disableHtmlEscaping()
                .addSerializationExclusionStrategy(estrategia)
                .registerTypeAdapter(LocalDateTime.class, serializadorFecha)
                .create();
    }
}
