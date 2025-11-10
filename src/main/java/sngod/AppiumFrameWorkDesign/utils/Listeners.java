package sngod.AppiumFrameWorkDesign.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import sngod.AppiumFrameWorkDesign.testutils.BaseTest;


public class Listeners extends BaseTest implements ITestListener {
    
    ExtentReports extent = ExtentReporterNG.getReporterObject();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); // Thread-safe ExtentTest

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test); // Store the test object in ThreadLocal
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Log the error
        extentTest.get().fail(result.getThrowable());

        try {
            // Get the driver instance from the failed test to take a screenshot
        	driver = (AndroidDriver) result.getTestClass().getRealClass().getField("driver")
        	        .get(result.getInstance());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        try {
            // Call the screenshot method and attach it to the report
            String screenshotPath = getScreenshot(result.getMethod().getMethodName(), driver);
            extentTest.get().addScreenCaptureFromPath(screenshotPath, result.getMethod().getMethodName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
      
    // Your screenshot method is perfect here
    public String getScreenshot(String testCaseName, AppiumDriver driver) throws IOException {
        File source = driver.getScreenshotAs(OutputType.FILE);
        
        String destinationFile = System.getProperty("user.dir") + "\\reports\\" + testCaseName + ".png";
        FileUtils.copyFile(source, new File(destinationFile));
        return destinationFile;
    }
    
    // ... other ITestListener methods ...
    
}






