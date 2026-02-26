package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.relevantcodes.extentreports.LogStatus;

public class HomePage extends BasePage {


	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}


	public void lunch_url(String url) {
		switch (url) {
		case "base_url":
			driver.get(prop.getData("base_url"));
			break;
		case "other_url":
			driver.get(json.getData("other_url"));
			break;
		default:
			System.out.println("Navigating to the application base url");
			driver.navigate().to(prop.getData("base_url"));
		}
		

	}

	
	public void verifyPage(String PageName) {
		if (isObjectDisplayed(By.xpath("//a[text()='" + PageName + "']"))) {
			updateReport("Home Page", "verifyHomePage", LogStatus.PASS, "user navigated to home page");
		}

	}

	public void navigateToMenu(String string) {
		elementClick(objectFind(By.xpath("//a[text()='" + string + "']")));
	}
}
