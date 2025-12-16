package in.stackroute.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage {
	
	//Web Elements
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	private WebElement addToCartButton1;
	
	@FindBy(id="add-to-cart-sauce-labs-bike-light")
	private WebElement addToCartButton2;
	
	@FindBy(xpath = "//div[@id='shopping_cart_container']//a")
	private WebElement viewCartButton;
	
	
	public AddToCartPage(WebDriver webDriver)
	{
		PageFactory.initElements(webDriver, this);
	}
	
	//User actions
	
	public void handleAddToCartFirstButtonClick()
	{
		addToCartButton1.click();
	}
	
	public void handleAddToCartSecondButtonClick()
	{
		addToCartButton2.click();
	}
	
	public void handleViewCartClick()
	{
		viewCartButton.click();
	}
}
