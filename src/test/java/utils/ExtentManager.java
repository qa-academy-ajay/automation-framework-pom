package utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Protocol;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	public static ExtentReports extent;
	private static String reportFileName = "Test-Automaton-Report" + ".html";
	private static String fileSeperator = System.getProperty("file.separator");
	private static String reportFilepath = System.getProperty("user.dir") + fileSeperator + "TestReport" + fileSeperator
			+ "ExtentReport"+ fileSeperator + TestListener.testClassName;
	private static String reportFileLocation = reportFilepath + fileSeperator + reportFileName;

	public static ExtentReports getInstance() {
		if (extent == null)
			createInstance();
		return extent;
	}

	public static ExtentReports createInstance() {

		String reportFilePathName = getReportPath(reportFilepath);
		ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter(reportFilePathName);

		htmlReporter.config().setDocumentTitle("Automation Report"); // Tittle of Report
		htmlReporter.config().setTheme(Theme.STANDARD);// Default Theme of Report
		htmlReporter.config().setReportName(reportFileName);
		htmlReporter.config().setTimeStampFormat("MMM dd, yyyy");
		htmlReporter.config().setEncoding("UTF-8");
		htmlReporter.config().setProtocol(Protocol.HTTPS);
		htmlReporter.config().setJS("js-string");
		htmlReporter.config().setCSS("css-string");
		
		
		extent = new ExtentReports(); // create object of ExtentReports
		extent.attachReporter(htmlReporter);

		// General information releated to application
		extent.setSystemInfo("Application Name", "Google Test");
		extent.setSystemInfo("User Name", "Ankur Jain");
		extent.setSystemInfo("Envirnoment", "Production");
		
		return extent;
	}
	
	private static String getReportPath(String path) {
		File testDirectory = new File(path);
		if (!testDirectory.exists()) {
			if (testDirectory.mkdirs()) {
				System.out.println("Test Report Directory is created: " + path);
				return reportFileLocation;
			} else {
				System.out.println("Failed to create directory: " + path);
				return System.getProperty("user.dir");
			}
		} else {
			System.out.println("Test Report Directory already exists: " + path);
		}
		return reportFileLocation;
	}

}

