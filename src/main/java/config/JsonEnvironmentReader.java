package config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonEnvironmentReader {
    private static JsonNode envConfig;

    static {
        try (InputStream inputStream = JsonEnvironmentReader.class.getClassLoader().getResourceAsStream("browsers.json")) {
            if (inputStream != null) {
                ObjectMapper mapper = new ObjectMapper();
                envConfig = mapper.readTree(inputStream);
            } else {
                throw new RuntimeException("browsers.json not found in the classpath!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load browsers.json", e);
        }
    }

    public static String getBrowser() {
        return envConfig.has("browser") ? envConfig.get("browser").asText() : "chrome";
    }

    public static boolean isHeadless() {
        return envConfig.has("headless") && envConfig.get("headless").asBoolean();
    }
}
