package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        try {
            FileInputStream fis =
                    new FileInputStream("src/main/resources/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static void set(String key, String value) {
        properties.setProperty(key, value);
        save();
    }

    private static void save() {
        try {
            FileOutputStream fos = new FileOutputStream("src/main/resources/config.properties");
            properties.store(fos, "Updated by framework");
            fos.close();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save config.properties", e);
        }

    }

}