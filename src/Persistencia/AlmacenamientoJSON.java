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

        JsonSerializer<LocalDateTime> serializer = new JsonSerializer<LocalDateTime>() {
            @Override
            public JsonElement serialize(LocalDateTime src, Type typeOfSrc, JsonSerializationContext context) {
                if (src == null) {
                    return JsonNull.INSTANCE;
                } else {
                    return new JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
                }
            }
        };

        JsonDeserializer<LocalDateTime> deserializer = new JsonDeserializer<LocalDateTime>() {
            @Override
            public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
                if (json == null || json.isJsonNull()) {
                    return null;
                } else {
                    return LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                }
            }
        };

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
