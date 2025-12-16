package in.stackroute.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import static org.testng.Assert.*;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import in.stackroute.base.BaseTest;
import in.stackroute.util.ExcelDataProvidetUtil;

public class LoginTest extends BaseTest {
	
	
	
	@Test(dataProvider = "LoginTestData")
	void givenValidUsernameandPasswordUserShouldSuccessfullyLoginToWebsite(String username,String password) throws InterruptedException
	{
		
			loginPage.enterCredentails(username, password);
			loginPage.handleLoginButtonClick();
			String pageTitle=loginPage.verifyLogin();
			assertTrue(pageTitle.contains("Products"));
		
			Reporter.log("Login Test execution completed...",true);
	}
	
	
//	@Test(priority = 2)
//	void givenInValidUsernameandPasswordUserShouldBeRedirectedToLoginPage() throws InterruptedException
//	{
//		webDriver.findElement(By.id("user-name")).sendKeys("standard");
//		webDriver.findElement(By.id("password")).sendKeys("secret");
//		webDriver.findElement(By.name("login-button")).click();
//		
//		
//		
//		String errorMessage=webDriver.findElement(By.xpath("//h3[@data-test='error']")).getText();
//		assertTrue(errorMessage.contains("Username and password do not match "));
////		assertTrue(webDriver.findElement(By.cssSelector("span[class='title']")).getText().contains("Products"));
//		
//		Thread.sleep(5000);
//	
//
//	}
	
	
	

}
