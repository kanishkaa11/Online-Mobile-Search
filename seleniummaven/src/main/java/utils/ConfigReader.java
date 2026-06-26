package utils;
 
import java.io.FileInputStream;
import java.util.Properties;
 
public class ConfigReader {
 
    private static Properties prop;
 
    public static void loadConfig() throws Exception {
        String path = System.getProperty("user.dir")
                + "/src/test/resources/config.properties";
 
        prop = new Properties();
        prop.load(new FileInputStream(path));
    }
 
    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}