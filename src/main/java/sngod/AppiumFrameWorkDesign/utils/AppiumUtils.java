package sngod.AppiumFrameWorkDesign.utils; // Assuming this is your utils package

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;


public class AppiumUtils extends AndroidActions {
    
       AndroidDriver driver;
       public AppiumUtils(AndroidDriver driver) {
    	   super(driver);
		this.driver = driver;
       }

    public void waitForElementToAppear(WebElement ele) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        // This is a more generic and useful wait condition
        wait.until(ExpectedConditions.visibilityOf(ele));
    }
    
}

