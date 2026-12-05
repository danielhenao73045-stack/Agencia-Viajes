package Persistencia;

import Modelos.*;
import com.google.gson.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;

public class AlmacenamientoJSON implements Almacenamiento {

    private static final String ARCHIVO = "agencia.json";
    private static final String TEMPORAL = "agencia.json.tmp";

    // Campos que NO se guardan para evitar ciclos infinitos al serializar.
    // Se agregaron miMunicipioOrigen, miMunicipioDestino y miServicioTransporte,
    // que cerraban ciclos (Municipio -> Trayecto -> Municipio y
    // ServicioTransporte -> ItinerarioTransporte -> ServicioTransporte).
    private static final Set<String> REFERENCIAS_INVERSAS = Set.of(
            "miHotel", "miMunicipio", "miMunicipioOrigen", "miMunicipioDestino",
            "miAerolinea", "miVehiculo", "miTrayecto", "miServicioTransporte",
            "miPlan", "miActividadTuristica", "miGuia", "miViaje", "miCliente",
            "miItinerarioTransporte", "miHabitacion"
    );

    private Gson gson = crearGson();

    private Gson crearGson() {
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

        JsonSerializer<LocalDateTime> serializer = (LocalDateTime src, Type typeOfSrc, JsonSerializationContext context) ->
                src == null ? JsonNull.INSTANCE : new JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        JsonDeserializer<LocalDateTime> deserializer = (JsonElement json, Type typeOfT, JsonDeserializationContext context) ->
                json == null || json.isJsonNull() ? null : LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        JsonDeserializer<Usuario> usuarioDeserializer = (JsonElement json, Type typeOfT, JsonDeserializationContext context) -> {
            if (json == null || json.isJsonNull()) {
                return null;
            }
            JsonObject obj = json.getAsJsonObject();
            if (obj.has("especialidad") || obj.has("idiomas")) {
                return context.deserialize(json, Guia.class);
            }
            return context.deserialize(json, Cliente.class);
        };

        JsonDeserializer<Vehiculo> vehiculoDeserializer = (JsonElement json, Type typeOfT, JsonDeserializationContext context) -> {
            if (json == null || json.isJsonNull()) {
                return null;
            }
            JsonObject obj = json.getAsJsonObject();
            if (obj.has("marca")) {
                return context.deserialize(json, Carro.class);
            }
            return context.deserialize(json, Aeronave.class);
        };

        return new GsonBuilder()
                .setPrettyPrinting()
                .addSerializationExclusionStrategy(estrategia)
                .registerTypeAdapter(LocalDateTime.class, serializer)
                .registerTypeAdapter(LocalDateTime.class, deserializer)
                .registerTypeAdapter(Usuario.class, usuarioDeserializer)
                .registerTypeAdapter(Vehiculo.class, vehiculoDeserializer)
                .create();
    }

    // Se escribe primero en un archivo temporal y solo si todo salio bien se
    // reemplaza agencia.json. Asi, si falla el guardado, el archivo anterior
    // no queda truncado ni corrupto.
    @Override
    public void guardar(Agencia laAgencia) throws Exception {
        Path temporal = Paths.get(TEMPORAL);
        try (FileWriter archivo = new FileWriter(temporal.toFile())) {
            gson.toJson(laAgencia, archivo);
        } catch (Throwable e) {
            Files.deleteIfExists(temporal);
            throw e;
        }
        Files.move(temporal, Paths.get(ARCHIVO), StandardCopyOption.REPLACE_EXISTING);
    }

    @Override
    public Agencia cargar() throws Exception {
        Agencia laAgencia;
        try (FileReader archivo = new FileReader(ARCHIVO)) {
            laAgencia = gson.fromJson(archivo, Agencia.class);
        }
        if (laAgencia != null) {
            laAgencia.reconstruirReferencias();
        }
        return laAgencia;
    }
}
