package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import factory.DriverFactory;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class BaseTest {
	
	
	
	//public void initBrowser(String browser) - Version 1 
	
//	public void initBrowser() {   
//		
//		String browser = ConfigReader.getProperty("browser"); //version 2 
//		
//		switch ( browser.toLowerCase())
//		{
//			case "chrome":
//				WebDriverManager.chromedriver().setup();
//				driver = new ChromeDriver();
//				break;
//				
//			case "edge":
//				WebDriverManager.edgedriver().setup();
//				driver = new EdgeDriver();
//				
//			default:
//				throw new IllegalArgumentException(
//						"Unsupported Browser: " + browser);
//				
//		}
//		
//		driver.manage().window().maximize();
//	}
	
	@Parameters("browser")
	@BeforeMethod
	public void setup(@Optional("chrome") String browser)
	{
		DriverFactory.initBrowser(browser);
		
		DriverFactory.getDriver().manage().window().maximize();
		DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout") )));
		DriverFactory.getDriver().get(ConfigReader.getProperty("sauceurl"));
	}	
	
	@AfterMethod
	public void tearDown()
	{
		DriverFactory.quitDriver();
	}
}
