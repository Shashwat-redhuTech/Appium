package sngod.AppiumFrameWorkDesign.utils; 

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	
	 static ExtentReports extent;
    // This method is static so it can be called without creating an object
    public static ExtentReports getReporterObject() {
        // Path where the report will be saved
        String path = System.getProperty("user.dir") + "\\reports\\index.html";
        
        // Configure the look of the report
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Appium Automation Results");
        reporter.config().setDocumentTitle("Test Results");

        // The main class that drives all reporting
        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "sngod"); // Personalized for you
        
        return extent; // Return the configured extent object
    }
}



