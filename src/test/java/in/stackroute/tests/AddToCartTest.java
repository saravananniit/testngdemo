package in.stackroute.tests;

import org.testng.annotations.Test;

import in.stackroute.base.BaseTest;

public class AddToCartTest extends BaseTest {
	
	
	
	@Test
	public void addItemsToCartTest() throws InterruptedException
	{
		addToCartPage.handleAddToCartFirstButtonClick();
		Thread.sleep(5000);
		addToCartPage.handleAddToCartSecondButtonClick();
		Thread.sleep(5000);
		addToCartPage.handleViewCartClick();
		
	}

}
