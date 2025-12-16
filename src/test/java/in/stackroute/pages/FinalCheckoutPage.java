package in.stackroute.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FinalCheckoutPage {
	
	//Web Elements
	@FindBy(xpath="//span[@class='title']")
	private WebElement pageTitle;
	
	
	@FindBy(xpath="//button[normalize-space()='Finish']")
	private WebElement finishButton;
	
	
	@FindBy(xpath="//h2[@class='complete-header']")
	private WebElement orderSuccess;
	
	
	@FindBy(xpath = "//button[normalize-space()='Back Home']")
	private WebElement backHomeButton;
	
	public FinalCheckoutPage(WebDriver webDriver)
	{
		PageFactory.initElements(webDriver, this);
	}
	
	//User actions
	
	public String verifyFinalCheckout()
	{
		return pageTitle.getText();
	}
	
	public String verifyOrderSuccess()
	{
		return orderSuccess.getText();
	}
	
	
	public void handleFinishClick()
	{
		finishButton.click();
	}
	
	public void handleBackHomeClick()
	{
		backHomeButton.click();
	}
}
