package in.stackroute.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
	//Web Elements
	@FindBy(xpath="//span[@class='title']")
	private WebElement pageTitle;
	
	@FindBy(id="first-name")
	private WebElement firstname;
	
	@FindBy(id="last-name")
	private WebElement lastname;
	
	@FindBy(id="postal-code")
	private WebElement postalCode;
	
	
	@FindBy(id="continue")
	private WebElement continueButton;
	
	
	public CheckoutPage(WebDriver webDriver)
	{
		PageFactory.initElements(webDriver, this);
	}
	
	//User actions
	
	public String verifyCheckout()
	{
		return pageTitle.getText();
	}
	
	public void fillCheckoutForm(String fname,String lname,String pcode)
	{
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		postalCode.sendKeys(pcode);
	}
	
	public void handleContinueClick()
	{
		continueButton.click();
	}
}
