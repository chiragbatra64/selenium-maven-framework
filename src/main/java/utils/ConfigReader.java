package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	private static Properties properties = new Properties();
	
	static {
		try {
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\resources\\config.properties");
			properties.load(fis);
		} catch (Exception e) {
			throw new RuntimeException("Unable to load config.properties");
		}
	}
	
	public static String get(String key) {
		if (System.getProperty(key) != null) {
			return System.getProperty(key);
		}
		return properties.getProperty(key);
	}
	
    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
