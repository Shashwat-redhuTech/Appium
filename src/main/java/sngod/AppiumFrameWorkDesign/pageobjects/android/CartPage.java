package sngod.AppiumFrameWorkDesign.pageobjects.android;

//import java.util.List;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import sngod.AppiumFrameWorkDesign.utils.AndroidActions;

public class CartPage extends AndroidActions {
	  AndroidDriver driver;
	    public CartPage(AndroidDriver driver) {
	        super(driver);
	        this.driver = driver;
	    
	        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	    }

@AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
public java.util.List<WebElement> productList;
	    

@AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
public WebElement totalAmount;

@AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
public WebElement termsButton;

@AndroidFindBy(id = "android:id/button1")
public WebElement closeButton;

@AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
public WebElement proceedButton;

@AndroidFindBy(className = "android.widget.CheckBox")
public WebElement checkBox;

@AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
public WebElement cartTitle;



public double getProductSum() {
	// 2. Initialize a variable to store the sum
	double sum = 0;

	// 3. Get the total number of products
	int count =  productList.size();

	// 4. Loop through each product
	for (int i = 0; i < count; i++) {
	    // Get the price text (e.g., "$120.0")
	    String amountString = productList.get(i).getText();
	    
	    // Remove the first character ('$') and convert the string to a number
	    Double price = Double.parseDouble(amountString.substring(1));
	    
	    // Add the price to the total sum
	        sum = sum + price;
	}
	return sum;
}

public double getDisplayedAmount() {
    // 1. Get the full text, e.g., "$ 123.45"
    String total = totalAmount.getText();
    
    // 2. Remove the first character ($), leaving " 123.45"
    String cleanedTotal = total.substring(1);
    
    // 3. Convert the string to a double and return it
    return Double.parseDouble(cleanedTotal);
    
}

public void acceptTerms() {
	longPressAction(termsButton);
	closeButton.click();
}

public void submitOrder() {
	checkBox.click();
	proceedButton.click();
}

public String getTitle() {
		return cartTitle.getText();
}
	    
}

