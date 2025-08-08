package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    static Properties prop;

    public static Properties initProperties() {
        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("config/config.properties");
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;
    }
}
// This class reads configuration properties from a file.
// It initializes a Properties object and loads the properties from the specified file path.
// The properties can then be accessed using the returned Properties object.
// The file path is relative to the project structure, and it should exist for the properties to be loaded successfully.
