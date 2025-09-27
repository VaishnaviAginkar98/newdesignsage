package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {

    Properties prop;

    // Constructor - load properties file
    public ReadConfig() {
        try {
            FileInputStream fis = new FileInputStream("C:/seleniumjava/sagesurfer/src/main/resources/config.properties");
            prop = new Properties();
            prop.load(fis);
        } catch (IOException e) {
            System.out.println("❌ Config file not found or could not be loaded: " + e.getMessage());
        }
    }

    // Getters for property values
    public String getApplicationURL() {
        return prop.getProperty("baseURL");
    }

    public String getUsername() {
        return prop.getProperty("username");
    }

    public String getPassword() {
        return prop.getProperty("password");
    }

    // ✅ New method to get locators from config file
    public String getLocator(String key) {
        return prop.getProperty(key);
    }
}




