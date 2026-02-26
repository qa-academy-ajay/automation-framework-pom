package utils;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import pages.BasePage;

public class TestListener implements ITestListener {

	public static ExtentTest test;
	public static String testName;
	public static String testClassName;

	/*
	 * private static ThreadLocal parentTest = new ThreadLocal(); private static
	 * ThreadLocal test = new ThreadLocal();
	 * 
	 * 
	 * public synchronized void onStart(ITestContext context) { ExtentTest parent =
	 * extent.createTest(getClass().getName()); parentTest.set(parent); }
	 * 
	 * 
	 * public synchronized void onFinish(ITestContext context) { extent.flush(); }
	 * 
	 * 
	 * public synchronized void onTestStart(ITestResult result) {
	 * System.out.println(("*** Running test method " +
	 * result.getMethod().getMethodName() + "...")); testName =
	 * result.getMethod().getMethodName(); testClassName =
	 * result.getTestClass().getName().replace("tests.", ""); ExtentTest child =
	 * ((ExtentTest)
	 * parentTest.get()).createNode(result.getMethod().getMethodName());
	 * test.set(child); }
	 * 
	 * 
	 * public synchronized void onTestSuccess(ITestResult result) { ((ExtentTest)
	 * test.get()).pass("Test passed"); }
	 * 
	 * 
	 * public synchronized void onTestFailure(ITestResult result) { ((ExtentTest)
	 * test.get()).fail(result.getThrowable()); }
	 * 
	 * 
	 * public synchronized void onTestSkipped(ITestResult result) { ((ExtentTest)
	 * test.get()).skip(result.getThrowable()); }
	 * 
	 * 
	 * public synchronized void onTestFailedButWithinSuccessPercentage(ITestResult
	 * result) {
	 * 
	 * } }
	 */

	public void onStart(ITestContext context) {
		System.out.println("*** Test Suite " + context.getName() + " started ***");
		testClassName = context.getAllTestMethods()[0].getInstance().getClass().toString().replace("class tests.", "");
		 System.out.println("Running Test Class is: " + testClassName);
		 
	}

	public void onFinish(ITestContext context) {
		System.out.println(("*** Test Suite " + context.getName() + " ending ***"));

		ExtentManager.extent.flush();
	}

	public void onTestStart(ITestResult result) {
		testName = result.getMethod().getMethodName();
		testClassName = result.getTestClass().getName().replace("tests.", "");
		ExtentReports extent = ExtentManager.getInstance();
		System.out.println(("*** Running test method " + result.getMethod().getMethodName() + "..."));

		test = extent.createTest((result.getMethod().getMethodName()));

	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("*** Executed " + result.getMethod().getMethodName() + " test successfully...");
		test.log(Status.PASS, "Test passed");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("*** Test execution " + result.getMethod().getMethodName() + " failed...");

		// attach screenshots to report
		try {

			test.fail("details", MediaEntityBuilder.createScreenCaptureFromPath(BasePage.getScreenshot()).build());

		} catch (IOException e) {
			System.out.println("An exception occured while taking screenshot " + e.getCause());
		}
		test.log(Status.FAIL, "Test Failed");
	}
	
	/*
	 * public void onTestFailure(ITestResult result) {
	 * System.out.println("*** Test execution " + result.getMethod().getMethodName()
	 * + " failed..."); test.log(Status.FAIL, "Test Failed"); }
	 */

	public void onTestSkipped(ITestResult result) {
		System.out.println("*** Test " + result.getMethod().getMethodName() + " skipped...");
		test.log(Status.SKIP, "Test Skipped");
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("*** Test failed but within percentage % " + result.getMethod().getMethodName());
	}
}
