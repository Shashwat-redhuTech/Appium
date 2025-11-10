package sngod.AppiumFrameWorkDesign;



import org.testng.Assert;
import org.testng.annotations.DataProvider;
//import org.testng.Assert;
import org.testng.annotations.Test;

import sngod.AppiumFrameWorkDesign.testutils.BaseTest;



public class eCommerce_tc_2 extends BaseTest {
    
	// Best pracice to reset app state before each test
//    @BeforeMethod
//    public void setActivityToHomePage() {
//
//    	((JavascriptExecutor) driver).executeScript("mobile: startActivity",
//
//    	ImmutableMap.of("intent", "com.androidsample.generalstore/com.androidsample.generalstore.MainActivity")
//
//    	);
//
//    	}
    
	
    @Test(dataProvider = "formData", groups = {"smoke"})
    public void fillFormPositive(String Name,String Gender,String Country) throws InterruptedException {
       form.setNameField(Name);
       form.setGender(Gender); 
       form.setCountrySelection(Country);
       form.submitForm();
    }
    
	
    @Test
   public void fillFormNegative() {
      form.setGender("Male");       form.setCountrySelection("Argentina");
      form.submitForm();
      String toastMessage  =   form.getToastMessage();
      Assert.assertEquals(toastMessage, "Please Enter your name");
   }
    


    @DataProvider(name = "formData")
    public Object[][] getData() {
        return new Object[][] { 
            { "sngod", "female", "Argentina" },
            { "Amit", "male", "Austria" } ,
            
        };
    }
    
    
    
}


