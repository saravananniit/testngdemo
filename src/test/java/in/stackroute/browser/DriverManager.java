package in.stackroute.browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

	static WebDriver webDriver;

	private DriverManager() {
	}

	public static WebDriver getDriver(String browserType) {
		String driverLocation = System.getProperty("user.dir") + "/lib/msedgedriver.exe";
		// set the driver location to the system path
		System.setProperty("webdriver.edge.driver", driverLocation);

		String browser = browserType.toLowerCase();

		switch (browser) {
		case "chrome":
			webDriver = new ChromeDriver();
			break;
		case "edge":
			webDriver = new EdgeDriver();
			break;
		case "firefox":
			webDriver = new FirefoxDriver();
			break;

		default:
			webDriver = new ChromeDriver();
			break;

		}
		
		return webDriver;
	}

}
