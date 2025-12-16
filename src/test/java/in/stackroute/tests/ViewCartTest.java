package in.stackroute.tests;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import in.stackroute.base.BaseTest;

public class ViewCartTest extends BaseTest {
	
	
	@Test
	
	public void viewItemsInCartTest() throws InterruptedException
	{
		Thread.sleep(5000);
	String pagetitle=	viewCartPage.verifyViewCart();
	
	
	assertTrue(pagetitle.contains("Your Cart"));
	
	Thread.sleep(5000);
	JavascriptExecutor  javascriptExecutor=(JavascriptExecutor)webDriver; 
	
	javascriptExecutor.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	Thread.sleep(5000);
	viewCartPage.handleCheckoutClick();
	}

}
