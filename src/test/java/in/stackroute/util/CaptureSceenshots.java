package in.stackroute.util;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureSceenshots {
	
	private CaptureSceenshots()
	{}
	
	public static String captureScreenshot(WebDriver webDriver)
	{
		TakesScreenshot takesScreenshot=(TakesScreenshot)webDriver;
		
		DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd-MM-yyyyHH-mm-ss");
		String time=dateTimeFormatter.format(LocalDateTime.now());
			
		String filePath=System.getProperty("user.dir")+"/screenshots/SourceLabs-"+time+"-error.png";
		File targetFile=new File(filePath);
		File sourceFile= takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		try
		{
			FileUtils.copyFile(sourceFile, targetFile);
		}
		catch(IOException exe)
		{
			exe.printStackTrace();
		}
		
		return filePath;
	}

}
