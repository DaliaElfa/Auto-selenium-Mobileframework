package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class CloudPlatformConfig {

    private static Properties properties = new Properties();

    static {
        try {
            FileInputStream fis =
                    new FileInputStream("src/main/resources/cloudplatform.properties");
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to load cloudplatform.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}

