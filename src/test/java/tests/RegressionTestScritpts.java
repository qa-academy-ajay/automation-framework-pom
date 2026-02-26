package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import org.testng.asserts.SoftAssert;


public class RegressionTestScritpts extends BaseTest {


	private WebDriver driver;

	@BeforeClass
	public void setUp() {
		driver = getDriver();
	}

	@Test(description = "verify home page")
	public void homePage_testOne() {
//		HomePage home = new HomePage(driver);
		System.out.println("Hey im in example test One");
//		home.saerchFlight_OneWay();

	}

	public void GoogleTittleValidation() {
		Assert.assertEquals(driver.getTitle(), "Google");
	}

	@Test
	public void GoogleLogoValidation() {
		boolean img = driver.findElement(By.xpath("//img[@id='hplogo']")).isDisplayed();
		Assert.assertTrue(img);
		Assert.assertFalse(img);
	}

}