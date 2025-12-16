package in.stackroute.listeners;

import java.awt.Desktop;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import in.stackroute.base.BaseTest;
import in.stackroute.util.CaptureSceenshots;

public class TestListener extends BaseTest implements ITestListener {

	private ExtentReports extentReports;
	private ExtentSparkReporter extentSparkReporter;
	private ExtentTest extentTest;
	private String filePath;

	public void onStart(ITestContext context) {

		DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd-MM-yyyyHH-mm-ss");
		String time=dateTimeFormatter.format(LocalDateTime.now());
		filePath=System.getProperty("user.dir")+"/reports/SourceLabs-"+time+"-report.html";
		extentReports=new ExtentReports();
		extentSparkReporter=new ExtentSparkReporter(filePath);
		extentReports.attachReporter(extentSparkReporter);
		
		extentSparkReporter.config().setDocumentTitle("SourceLabs Reports");
		extentSparkReporter.config().setReportName("SauceLabs Report");
		extentSparkReporter.config().setTheme(Theme.STANDARD);
		
		extentReports.setSystemInfo("Hostname", "Localhost");
		extentReports.setSystemInfo("Environment", "QA");
		extentReports.setSystemInfo("OS Name", "WIN11");
		extentReports.setSystemInfo("Tester", "Durai");
		
		extentTest=extentReports.createTest("SauceLabs");
		
	}

	public void onTestSuccess(ITestResult result) {
		extentTest.log(Status.PASS, "Test Class :"+result.getClass().getName()
				+ " Test Metthod "+result.getMethod().getMethodName());
		
	}

	public void onTestFailure(ITestResult result) {
		extentTest.log(Status.FAIL, "Test Class :"+result.getClass().getName()
				+ " Test Metthod "+result.getMethod().getMethodName());
		
		
		extentTest.addScreenCaptureFromPath(CaptureSceenshots.captureScreenshot(webDriver));
	}

	public void onTestSkipped(ITestResult result) {
		extentTest.log(Status.SKIP, "Test Class :"+result.getClass().getName()
				+ " Test Metthod "+result.getMethod().getMethodName());

	}

	public void onFinish(ITestContext context) {
		
		extentReports.flush();
		
		try
		{
			Desktop.getDesktop().browse(new java.io.File(filePath).toURI());
		}
		catch(Exception exe)
		{
			exe.printStackTrace();
		}

	}

}
