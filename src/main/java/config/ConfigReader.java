package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream != null) {
                properties.load(inputStream);
            } else {
                throw new RuntimeException("config.properties not found in the classpath!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties");
        }
    }

    public static String getBaseUrl() {
        return properties.getProperty("base_url");
    }

    public static int getGlobalWait() {
        return Integer.parseInt(properties.getProperty("global_wait", "10"));
    }

    public static int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicit_wait", "5"));
    }
}
