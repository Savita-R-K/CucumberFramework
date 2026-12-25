package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class PropertiesManager {

    private static final ThreadLocal<Properties> prop =
            new ThreadLocal<>();

    public static void initProp() {
        Properties properties;
        try {
            properties = new Properties();
            properties.load(Files.newInputStream(
                    Paths.get(System.getProperty("user.dir") + "/src/test/resources/GlobalData.properties")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        prop.set(properties);
    }

    public static Properties getPropRef() {
        return prop.get();
    }
    public static void removePropRef() {
        prop.remove();
    }


    public static String getProp(String key) {
        return prop.get().getProperty(key);
    }

    public static void setProp(String key, String value) {
        prop.get().setProperty(key,value);
    }

}
