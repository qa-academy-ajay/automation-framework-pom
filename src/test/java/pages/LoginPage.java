package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "userName")
	WebElement username;
	@FindBy(name = "password")
	WebElement userPassword;
	@FindBy(name = "login")
	WebElement submitBtn;

	public void login() {
		setUsername();
		setPassword();
		submitBtn.click();

	}

	public void setUsername() {
		username.click();
		username.sendKeys(json.getData("username"));
//		updateReport("Home Page", "verifyHomePage", LogStatus.PASS, "user navigated to home page");
	}

	public void setPassword() {
		userPassword.click();
		userPassword.sendKeys(json.getData("password"));
//		updateReport("Home Page", "verifyHomePage", LogStatus.PASS, "user navigated to home page");
	}

	public void logout() {

	}
}
