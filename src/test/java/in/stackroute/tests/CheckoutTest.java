package in.stackroute.tests;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import in.stackroute.base.BaseTest;

public class CheckoutTest extends BaseTest {
	
	
	
	@Test(dataProvider = "CheckoutTestData")
	public void checkoutTest(String fname,String lname,String pcode) throws InterruptedException
	{
		
		Thread.sleep(5000);
		JavascriptExecutor  javascriptExecutor=(JavascriptExecutor)webDriver; 
		javascriptExecutor.executeScript("window.scrollTo(0,0)");
		Thread.sleep(5000);
		
		String pageTitle=checkoutPage.verifyCheckout();
		
		assertTrue(pageTitle.contains("Your Information"));
		Thread.sleep(5000);
		
		checkoutPage.fillCheckoutForm(fname, lname, pcode);
		Thread.sleep(3000);
		javascriptExecutor.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		checkoutPage.handleContinueClick();
	}

}
