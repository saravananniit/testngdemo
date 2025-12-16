package in.stackroute.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewCartPage {
	
	//Web Elements
	@FindBy(xpath="//span[@class='title']")
	private WebElement pageTitle;
	
	@FindBy(xpath="//button[normalize-space()='Checkout']")
	private WebElement checkoutButton;
	
	
	
	
	public ViewCartPage(WebDriver webDriver)
	{
		PageFactory.initElements(webDriver, this);
	}
	
	//User actions
	
	public String verifyViewCart()
	{
		return pageTitle.getText();
	}
	
	public void handleCheckoutClick()
	{
		checkoutButton.click();
	}
}
