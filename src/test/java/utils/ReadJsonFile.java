package utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadJsonFile {
	
	private String jsonfileName = null;

	public String getTestDataFileName() {
		if (TestListener.testClassName.equalsIgnoreCase("RegressionTestScripts")) {
			jsonfileName = System.getProperty("user.dir") + "\\resources\\RegressionTestData.json";

		} else if (TestListener.testClassName.equalsIgnoreCase("SmokeTestScripts")) {
			jsonfileName = System.getProperty("user.dir") + "\\resources\\SmokeTestData.json";

		}
		return jsonfileName;

	}

	public String getData(String key) {
		String value = null;
		// JSON parser object to parse read file
		JSONParser jsonParser = new JSONParser();
		try (FileReader reader = new FileReader(getTestDataFileName())) {

			// Read JSON file
			Object obj = jsonParser.parse(reader);
			JSONObject object = (JSONObject) obj;
			JSONObject listObject = (JSONObject) object.get(TestListener.testName);
			value = (String) listObject.get(key);
		} catch (FileNotFoundException e) {
			System.out.println("File Not Found");
		} catch (ParseException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (NullPointerException e) {
			System.out.println("Test name OR TestData Not Found");
		}

		return value;

	}

}
