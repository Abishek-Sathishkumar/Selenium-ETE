package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import factory.DriverFactory;

public class Screenshots {
	
	public static String takeScreenshot(String fileName) 
	{
		try {
			TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
			
			File src = ts.getScreenshotAs(OutputType.FILE);
			
			String dest = "./screenshots/"+ fileName + ".png";
			
			FileUtils.copyFile(src, new File(dest));
			
			return dest;
			
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		return null;
	}

}
