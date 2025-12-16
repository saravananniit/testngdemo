package in.stackroute.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import static org.testng.Assert.*;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import in.stackroute.base.BaseTest;
import in.stackroute.util.ExcelDataProvidetUtil;

public class LogoutTest extends BaseTest {
	
	
	
	@Test
	void logoutTest() throws InterruptedException
	{
			Thread.sleep(5000);
			
			logoutPage.handleBurgerMenuClick();
			
			Thread.sleep(3000);
			logoutPage.handleLogoutClick();
	}
		
		
	}
	
	
