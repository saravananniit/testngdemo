package in.stackroute.tests;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import in.stackroute.base.BaseTest;

public class FinalCheckoutTest extends BaseTest {
	
	
	
	@Test
	public void finalCheckoutTest() throws InterruptedException
	{
		
		Thread.sleep(5000);
		JavascriptExecutor  javascriptExecutor=(JavascriptExecutor)webDriver; 
		javascriptExecutor.executeScript("window.scrollTo(0,0)");
		Thread.sleep(5000);
		
		String pageTitle=finalCheckoutPage.verifyFinalCheckout();
		
		assertTrue(pageTitle.contains("Overview"));
		Thread.sleep(5000);
		
		javascriptExecutor.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		finalCheckoutPage.handleFinishClick();
		
		Thread.sleep(3000);
		String orderSucess=finalCheckoutPage.verifyOrderSuccess();
		assertTrue(orderSucess.contains("Thank you for your order!"));
		Thread.sleep(3000);
		finalCheckoutPage.handleBackHomeClick();
	}

}
