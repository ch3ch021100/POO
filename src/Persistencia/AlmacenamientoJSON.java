package Persistencia;

import Modelos.Agencia;
import Modelos.Cliente;
import Modelos.Guia;
import Modelos.Usuario;
import com.google.gson.*;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AlmacenamientoJSON implements Almacenamiento {

    private final String ruta = "agencia.json";

    private Gson crearGson() {
        DateTimeFormatter formato = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        return new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDateTime.class, new JsonSerializer<LocalDateTime>() {
                    @Override
                    public JsonElement serialize(LocalDateTime src, Type typeOfSrc, JsonSerializationContext context) {
                        return new JsonPrimitive(src.format(formato));
                    }
                })
                .registerTypeAdapter(LocalDateTime.class, new JsonDeserializer<LocalDateTime>() {
                    @Override
                    public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
                        return LocalDateTime.parse(json.getAsString(), formato);
                    }
                })
                .registerTypeAdapter(Usuario.class, new JsonSerializer<Usuario>() {
                    @Override
                    public JsonElement serialize(Usuario src, Type typeOfSrc, JsonSerializationContext context) {
                        JsonObject json = context.serialize(src, src.getClass()).getAsJsonObject();
                        if (src instanceof Cliente) {
                            json.addProperty("tipo", "Cliente");
                        } else if (src instanceof Guia) {
                            json.addProperty("tipo", "Guia");
                        }
                        return json;
                    }
                })
                .registerTypeAdapter(Usuario.class, new JsonDeserializer<Usuario>() {
                    @Override
                    public Usuario deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                        JsonObject jsonObject = json.getAsJsonObject();
                        String tipo = jsonObject.get("tipo").getAsString();

                        if (tipo.equals("Cliente")) {
                            return context.deserialize(jsonObject, Cliente.class);
                        } else if (tipo.equals("Guia")) {
                            return context.deserialize(jsonObject, Guia.class);
                        }
                        return null;
                    }
                })
                .create();
    }

    @Override
    public void guardar(Agencia agencia) throws Exception {
        Gson gson = crearGson();
        try (FileWriter writer = new FileWriter(this.ruta)) {
            gson.toJson(agencia, writer);
        }
    }

    @Override
    public Agencia cargar() throws Exception {
        Gson gson = crearGson();
        try (FileReader reader = new FileReader(this.ruta)) {
            return gson.fromJson(reader, Agencia.class);
        }
    }
}