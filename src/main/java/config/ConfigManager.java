package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    private static Properties properties;

    static {
        properties = new Properties();
        try{
            InputStream  input = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties");
            properties.load(input);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static String getS(String key){
        return properties.getProperty(key);
    }

}
