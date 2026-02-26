package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class SmokeTestScripts extends BaseTest {

	private WebDriver driver;

	@BeforeClass
	public void setUp() {
		driver = getDriver();
	}

	@Test(description = "verify login with valid details")
	public void loginWithValidCredentials() {
		LoginPage login = new LoginPage(driver);
		HomePage home = new HomePage(driver);

		home.lunch_url("base_url");
		home.navigateToMenu("SIGN-ON");
		login.login();
		home.verifyPage("SIGN-OFF");
	}
	
	@Test(description = "verify login")
	public void loginWithInValidCredentials() {
		LoginPage login = new LoginPage(driver);
		HomePage home = new HomePage(driver);
		
		home.lunch_url("other_url");
		home.navigateToMenu("SIGN-ON");
		login.login();
		home.verifyPage("SIGN-OFF");
	}

}