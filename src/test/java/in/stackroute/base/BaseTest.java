package in.stackroute.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import in.stackroute.browser.DriverManager;
import in.stackroute.pages.AddToCartPage;
import in.stackroute.pages.CheckoutPage;
import in.stackroute.pages.FinalCheckoutPage;
import in.stackroute.pages.LoginPage;
import in.stackroute.pages.LogoutPage;
import in.stackroute.pages.ViewCartPage;
import in.stackroute.util.CaptureSceenshots;
import in.stackroute.util.ExcelDataProvidetUtil;


public class BaseTest {

	protected static WebDriver webDriver;
	protected static LoginPage loginPage;
	protected static AddToCartPage addToCartPage;
	protected static ViewCartPage viewCartPage;
	protected static CheckoutPage checkoutPage;
	protected static FinalCheckoutPage finalCheckoutPage;
	protected static LogoutPage logoutPage;

	@BeforeSuite
	@Parameters({"browser","websiteurl"})
	public void setUp(String browserType,String websiteUrl) {
		
		webDriver=DriverManager.getDriver(browserType);
		
		Reporter.log("Driver Loaded ....",true);
		webDriver.get(websiteUrl);
		webDriver.manage().window().maximize();
		Reporter.log("Website "+ webDriver.getCurrentUrl()+ " loaded...",true);
	
		
		
		
	}
	
	@DataProvider(name = "LoginTestData")
	public Object[][] readTestData()
	{
		return ExcelDataProvidetUtil.readDataFromExcel();
	}
	
	
	@DataProvider(name = "CheckoutTestData")
	public Object[][] readCheckoutData()
	{
		return ExcelDataProvidetUtil.readDataFromCheckoutSheet();
	}
	
	
	
	
	@BeforeTest
	public void initilizePageObject()
	{
		loginPage=new LoginPage(webDriver);
		addToCartPage=new AddToCartPage(webDriver);
		viewCartPage=new ViewCartPage(webDriver);
		checkoutPage=new CheckoutPage(webDriver);
		finalCheckoutPage=new FinalCheckoutPage(webDriver);
		logoutPage=new LogoutPage(webDriver);
		
		Reporter.log("POM Imnitilized",true);
	}
	
	@AfterTest
	public void cleanUpPageObject()
	{
		loginPage=null;
		addToCartPage=null;
		viewCartPage=null;
		checkoutPage=null;
		finalCheckoutPage=null;
		logoutPage=null;
	}
	
	@AfterMethod
	public void captureScreenShotForTestFailure(ITestResult iTestResult)
	{
		if(iTestResult.getStatus() == ITestResult.FAILURE)
			CaptureSceenshots.captureScreenshot(webDriver);
	}
	
	
	@AfterSuite
	public void tearDown() {
		if (webDriver != null)
			webDriver.quit();
		System.out.println("tearhDown Executed");
	}
}
