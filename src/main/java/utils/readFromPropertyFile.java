package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class readFromPropertyFile {
	
	static FileInputStream fis;
	static Properties prop;
	
	public static void getFile(String FileName) throws IOException {
		fis = new FileInputStream("./src/test/resources/" + FileName + ".properties");
		prop = new Properties();
		prop.load(fis);
	}
	
	public static String getValueofKey(String Value) {
		String property = prop.getProperty(Value);
		return property;
	}
	
}
