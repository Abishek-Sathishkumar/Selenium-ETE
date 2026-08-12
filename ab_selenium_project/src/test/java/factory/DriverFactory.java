package factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class DriverFactory {
	
	//version 5 
		private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
		
		
		
//		protected WebDriver driver;
		//We are going to use getters and setter 
		public static WebDriver getDriver()
		{
			return driver.get();
		}
		
		public static void setDriver(WebDriver webdriver)
		{
			driver.set(webdriver);
		}
		
		public static void unload()
		{
			driver.remove();
			
		}
		
		public static void initBrowser(String browser)
		{
			
			System.out.println("Browser received from testNG");
			//String browser = ConfigReader.getProperty("browser"); //version 2 
//			
			switch ( browser.toLowerCase())
			{
				case "chrome":
					
					System.out.println("chrome received");
					
					ChromeOptions chromeOptions = new ChromeOptions();  //version 3
					
					if(Boolean.parseBoolean(ConfigReader.getProperty("headless"))) 
					{
						chromeOptions.addArguments("--headless=new");
					}
					
					if(Boolean.parseBoolean(ConfigReader.getProperty("incognito")))
					{
						chromeOptions.addArguments("--incognito");
					}
					
					chromeOptions.setAcceptInsecureCerts(Boolean.parseBoolean(ConfigReader.getProperty("acceptInsecureCerts")));
					
					WebDriverManager.chromedriver().setup();
					setDriver( new ChromeDriver(chromeOptions));
					break;
					
				case "edge":
					
					System.out.println("Edge received");
					
					EdgeOptions edgeOptions = new EdgeOptions();  //version 3
					
					if(Boolean.parseBoolean(ConfigReader.getProperty("headless")))
					{
						edgeOptions.addArguments("--headless=new");
					}
					
					if(Boolean.parseBoolean(ConfigReader.getProperty("incognito")))
					{
						edgeOptions.addArguments("--incognito");
					}
					
					edgeOptions.setAcceptInsecureCerts(Boolean.parseBoolean(ConfigReader.getProperty("acceptInsecureCerts")) );
					
					WebDriverManager.edgedriver().setup();
					setDriver( new EdgeDriver(edgeOptions));
					System.out.println("After Edge Launch");
					break;
					
				case "firefox":
					
					System.out.println("Firefox received");
					
					FirefoxOptions firefoxOptions = new FirefoxOptions();  //version 3
					
					if(Boolean.parseBoolean(ConfigReader.getProperty("headless")))
					{
						firefoxOptions.addArguments("--headless");
					}
					
					if(Boolean.parseBoolean(ConfigReader.getProperty("incognito")))
					{
						firefoxOptions.addArguments("--incognito");
					}
					
					firefoxOptions.setAcceptInsecureCerts(Boolean.parseBoolean(ConfigReader.getProperty("acceptInsecureCerts")) );
					
					WebDriverManager.firefoxdriver().setup();
					setDriver( new FirefoxDriver(firefoxOptions));
					System.out.println("After Edge Launch");
					break;
					
				default:
					throw new IllegalArgumentException(
							"Unsupported Browser: " + browser);
					
			}
			
//			getDriver().manage().window().maximize();
//			
//			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout"))));
//			
//			getDriver().get(ConfigReader.getProperty("url"));
			
		}
		
		public static void quitDriver()
		{
			if(getDriver()!=null)
			{
				getDriver().quit();
				
				unload();
			}
		}
	
	

}
