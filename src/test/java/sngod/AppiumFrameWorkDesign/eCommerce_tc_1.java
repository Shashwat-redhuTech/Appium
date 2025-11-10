package sngod.AppiumFrameWorkDesign;

import org.testng.Assert;
import org.testng.annotations.Test;

import sngod.AppiumFrameWorkDesign.pageobjects.android.CartPage;
//import sngod.AppiumFrameWorkDesign.pageobjects.android.FormPage;
import sngod.AppiumFrameWorkDesign.pageobjects.android.ProductCatalog;
import sngod.AppiumFrameWorkDesign.testutils.BaseTest;

//import java.util.List;


public class eCommerce_tc_1 extends BaseTest {
    
    @Test
    public void fillForm() throws InterruptedException {
        // Form Page Actions
        form.setNameField("sngod");
        form.setGender("Female");
        form.setCountrySelection("Austria");
        ProductCatalog productCatalog = form.submitForm(); // This returns the next page object
      
        // Product Catalog Page Actions
        productCatalog.addToCart1();
        productCatalog.addToCart2();
        CartPage cartPage = productCatalog.goToCartPage();
        String title = cartPage.getTitle();
        Assert.assertEquals(title, "Cart");
        // This returns the next page object

        // Cart Page Actions and Assertions
        
        double totalSum = cartPage.getProductSum();
        double displayedFormattedSum = cartPage.getDisplayedAmount();
        Assert.assertEquals(totalSum, displayedFormattedSum);
        
           cartPage.acceptTerms();
           cartPage.submitOrder();
           
    }
    
    
}



