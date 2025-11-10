package sngod.AppiumFrameWorkDesign.pageobjects.android;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import sngod.AppiumFrameWorkDesign.utils.AndroidActions;

public class ProductCatalog extends AndroidActions {
    AndroidDriver driver;
    
    public ProductCatalog(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    
    // Corrected the XPath by moving the parenthesis
    @AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart'])[1]")
    private WebElement addToCartBtn1;
    
    @AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart'])[2]")
    private WebElement addToCartBtn2;
    
    @AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement cartBtn;
    
    public void addToCartByIndex(int index) {
        // This is a more advanced way, but for now, your way is fine.
        // For example: driver.findElements(By.id("...productAddCart")).get(index).click();
    }
    
    public void addToCart1() {
        addToCartBtn1.click();
    }
    
    public void addToCart2() {
        addToCartBtn2.click();
    }
    
   
    
    public CartPage goToCartPage() throws InterruptedException {
        cartBtn.click();
        Thread.sleep(2000);
        return new CartPage(driver);
    }
    
 
    
}
