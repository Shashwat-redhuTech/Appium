package sngod.AppiumFrameWorkDesign.testutils;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import sngod.AppiumFrameWorkDesign.pageobjects.android.FormPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;


public class BaseTest {

    public AndroidDriver driver;
    public AppiumDriverLocalService service;
    public FormPage form; // Changed to follow Java naming conventions

    @BeforeMethod(alwaysRun = true)
    public void configureAppium() throws IOException {
   
    	  Properties prop = new Properties();
          // Using a relative path to make the project portable
          FileInputStream fis = new FileInputStream("C:\\Users\\shash\\eclipse-workspace\\AppiumFrameWorkDesign\\src\\main\\java\\sngod\\AppiumFrameWorkDesign\\pageobjects\\resources\\data.properties");
          prop.load(fis);
        String ipAddress = prop.getProperty("ipAddress");
        String port = prop.getProperty("port");
        String AppPath = prop.getProperty("AppPath");
        String deviceName = prop.getProperty("deviceName");
        String ChromedriverExecutable = prop.getProperty("chromedriverExecutable");

        // Start Appium Server programmatically
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File("C:\\Users\\shash\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress(ipAddress)
                .usingPort(Integer.parseInt(port))
                .build();
        service.start();

        // Configure Appium capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(deviceName);
        options.setChromedriverExecutable(ChromedriverExecutable);
        options.setApp(AppPath);
        options.setAutomationName("UiAutomator2");
           
        // Create Driver instance
        driver = new AndroidDriver(service.getUrl(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        form = new FormPage(driver);
    }
    
    // ... your reusable action methods ...
    
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }
    }
}

