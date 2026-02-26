package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadPropertiesFile {

	String PropertiesFilePath = System.getProperty("user.dir") + "\\resources\\ConfigTest.properties";
	String value;
	
	public String getData(String key) {
		try {
			File file = new File(PropertiesFilePath);
			FileInputStream fileInput = new FileInputStream(file);
			Properties prop = new Properties();
			prop.load(fileInput);
			value = prop.getProperty(key);
			if(value==null) {
				System.out.println("Element Key not found in ConfigTest.properties file.");
			}
			
			fileInput.close();

		} catch (FileNotFoundException e) {
			System.out.println("File Not Found");
		} catch (IOException e) {
			e.printStackTrace();
		}catch (NullPointerException e) {
			
		}
		return value;
	}

}
