package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties defaultProps;
    static {
        try {
            // create and load default properties
             defaultProps = new Properties();

            FileInputStream file = new FileInputStream(
                    "src/main/resources/config.properties"
            );
            defaultProps.load(file);
            file.close();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load config.properties", e
            );
        }
    }

    public static String getProperty(String key) {
        return defaultProps.getProperty(key);
    }
}
