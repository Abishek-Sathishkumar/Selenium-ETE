package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import factory.DriverFactory;

public class JSExecutorPage {

//	By btn = By.id("doubleClickBtn");
	
	public static void jsClick(WebElement element)
	{
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
		
		js.executeScript("arguments[0].click();", element);
	}
	
	// Scroll to Element
	
	public static void scrollToElement(By locator)
	{
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
		
		WebElement element = DriverFactory.getDriver().findElement(locator);
		
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	//Scroll to Top 
	
	public static void scrollToTop()
	{
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
		
		js.executeScript("window.scrollTo(0,0)");
	}
	
	// Scroll to Bottom
	
	public static void scrollToBottom()
	{
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	}
}
