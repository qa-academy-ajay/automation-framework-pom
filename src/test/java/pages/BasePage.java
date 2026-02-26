package pages;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.log4testng.Logger;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.relevantcodes.extentreports.LogStatus;

import utils.ReadJsonFile;
import utils.ReadPropertiesFile;
import utils.TestListener;

public class BasePage {

	public static  WebDriver driver = null;
	private WebDriverWait wait;
	public static ExtentTest test;
	public static Logger log = Logger.getLogger(BasePage.class);

	public static ReadPropertiesFile prop= new ReadPropertiesFile();
	public static ReadJsonFile json= new ReadJsonFile();
	
	
	String jsonfile = System.getProperty("user.dir") + "\\resources\\data.json";


	public BasePage(WebDriver driver) {
		BasePage.driver = driver;
	}

	public String readJason(String key) {
		String value = null;
		// JSON parser object to parse read file
		JSONParser jsonParser = new JSONParser();
		try (FileReader reader = new FileReader(jsonfile)) {

			// Read JSON file
			Object obj = jsonParser.parse(reader);
			JSONObject object = (JSONObject) obj;
			JSONObject listObject = (JSONObject) object.get(TestListener.testName);

			value = (String) listObject.get(key);

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return value;

	}

	public static String getScreenshot() {

		String targetLocation = null;
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String fileSeperator = System.getProperty("file.separator");
		String screenShotName = timeStamp + ".png";
		String reportsPath = System.getProperty("user.dir") + fileSeperator + "TestReport" + fileSeperator
				+ "Screenshots"+ fileSeperator + TestListener.testClassName + fileSeperator + TestListener.testName;
		log.info("Screen shots reports path - " + reportsPath);
		try {
			File file = new File(reportsPath) ; 
			if (!file.exists()) {
				if (file.mkdirs()) {
					log.info("Directory: " + file.getAbsolutePath() + " is created!");
				} else {
					log.info("Failed to create directory: " + file.getAbsolutePath());
				}

			}

			File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			targetLocation = file + fileSeperator + screenShotName;// define location
			File targetFile = new File(targetLocation);
			log.info("Screen shot file location - " + screenshotFile.getAbsolutePath());
			log.info("Target File location - " + targetFile.getAbsolutePath());
			FileHandler.copy(screenshotFile, targetFile);

		} catch (FileNotFoundException e) {
			log.info("File not found exception occurred while taking screenshot " + e.getMessage());
		} catch (Exception e) {
			log.info("An exception occurred while taking screenshot " + e.getCause());
		}

		return targetLocation;
	}

	
	public void updateReport(String pageName, String methodName, LogStatus status, String stepMessage) {
		String screenshotPath = getScreenshot();
		if (status.equals(LogStatus.PASS)) {
			try {
				test.pass(pageName + ":" + methodName + ":" + stepMessage, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} else {
			try {
				test.fail(pageName + ":" + methodName + ":" + stepMessage, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}

	public WebElement objectFind(By by) {
		return driver.findElement(by);
	}

	public void objectType(By by, String text) {
		objectFind(by).sendKeys(text);
	}

	public void elementType(WebElement input, String text) {
		input.sendKeys(text);
	}

	public void objectClick(By by) {
		objectFind(by).click();
	}

	public void elementClick(WebElement element) {
		element.click();
	}

	public boolean isElementDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public boolean isObjectDisplayed(By by) {
		try {
			return objectFind(by).isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public String objectGetText(By by) {

		return objectFind(by).getText().trim();
	}

	public String elementGetText(WebElement element) {

		return element.getText().trim();
	}

	public boolean isObjectsPresent(By by) {
		try {
			driver.findElements(by);
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public boolean isElementPresent(WebElement element) {
		try {
			element.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public void waitForElementToAppear(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void waitForObjectToAppear(By by) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}

	public void implicitlyWait(long time) {
		driver.manage().timeouts().implicitlyWait(time, TimeUnit.SECONDS);
	}

	public void explicitlyWaitForObject(By by, long time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}

	public void explicitlyWaitForElement(WebElement element, long time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void waitForObjectToDisappear(By by) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
	}

	public void waitForElementToDisappear(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForObjectTextToDisappear(By by, String text) {
		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(by, text)));
	}

	public void waitForElementTextToDisappear(WebElement element, String text) {
		wait.until(ExpectedConditions.not(ExpectedConditions.textToBePresentInElement(element, text)));
	}

	public void open(String url) {
		driver.get(url);
	}

}
