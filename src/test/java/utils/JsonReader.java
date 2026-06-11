package utils;

import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {

    private static JSONObject jsonObject;

    static {
        try {
            String content = new String(Files.readAllBytes(
                    Paths.get("src/test/resources/data/login.json")));

            jsonObject = new JSONObject(content);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {

        String[] keys = key.split("\\.");
        JSONObject current = jsonObject;

        for (int i = 0; i < keys.length - 1; i++) {
            current = current.getJSONObject(keys[i]);
        }

        return current.getString(keys[keys.length - 1]);
    }
}