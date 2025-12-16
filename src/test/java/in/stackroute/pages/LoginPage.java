package in.stackroute.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//Web Elements
	@FindBy(id="user-name")
	private WebElement username;
	
	@FindBy(id="password")
	private WebElement password;
	
	@FindBy(name="login-button")
	private WebElement loginButton;

	@FindBy(xpath = "//span[@class='title']")
	private WebElement pageTitle;
	
	
	public LoginPage(WebDriver webDriver)
	{
		PageFactory.initElements(webDriver, this);
	}
	
	//User actions
	
	public void enterCredentails(String uname,String pass)
	{
		username.sendKeys(uname);
		password.sendKeys(pass);
	}
	
	public void handleLoginButtonClick()
	{
		loginButton.click();
	}
	
	public String verifyLogin()
	{
		return pageTitle.getText();
	}
	
}
