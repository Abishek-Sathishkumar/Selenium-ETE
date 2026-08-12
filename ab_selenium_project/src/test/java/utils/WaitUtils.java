package utils;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;

public class WaitUtils {
	
	private static final int TIMEOUT = 10;
	
	public static WebDriverWait getWait() {
		
		return new WebDriverWait(DriverFactory.getDriver(),Duration.ofSeconds(TIMEOUT));
	}
	
	public static void waitForVisiblity(WebElement element)
	{
		getWait().until(ExpectedConditions.visibilityOf(element));
	}
	
	public static void waitForClickable(WebElement element)
	{
		getWait().until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public static FluentWait<WebDriver> fluentWait()
	{
		return new FluentWait<>(DriverFactory.getDriver()).withTimeout(Duration.ofSeconds(TIMEOUT)).pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
	}
	
	
	

}
