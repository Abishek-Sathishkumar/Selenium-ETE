package tests;

import java.util.Set;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.WindowHandles;
import utils.ConfigReader;

public class WindowHandlesTest extends BaseTest{

	WindowHandles windowHandles;
	
	@BeforeMethod
	public void initPage()
	{
		windowHandles = new WindowHandles();
	}
	
	@Test
	
	public void verifyNewTab()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/browser-windows");
		
		String parentWindow = DriverFactory.getDriver().getWindowHandle();
		
		windowHandles.clickNewTab();
		
		Set<String> windows = DriverFactory.getDriver().getWindowHandles();
		
		for(String window : windows)
		{
			if(!window.equals(parentWindow))
			{
				DriverFactory.getDriver().switchTo().window(window);
				
				System.out.println(DriverFactory.getDriver().getCurrentUrl());
				
				DriverFactory.getDriver().close();
			}
		}
		
		DriverFactory.getDriver().switchTo().window(parentWindow);
	}
	
	@Test
	
	public void verifyNewWindow()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/browser-windows");
		
		String parentWindow = DriverFactory.getDriver().getWindowHandle();
		
		windowHandles.clickNewWindow();
		
		Set<String> windows = DriverFactory.getDriver().getWindowHandles();
		
		for(String window : windows)
		{
			if(!window.equals(parentWindow))
			{
				DriverFactory.getDriver().switchTo().window(window);
				
				System.out.println(DriverFactory.getDriver().getTitle());
				
				DriverFactory.getDriver().close();
			}
		}
		DriverFactory.getDriver().switchTo().window(parentWindow);
		
		
	}
	
//	@Test
	
//	public void verifyNewWindowMessage()  //very rare in real time and it will stuck due to page source
//	{
//		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/browser-windows");
//		
//		String parentWindow = DriverFactory.getDriver().getWindowHandle();
//		
//		windowHandles.clickNewWindowMsg();
//		
//		Set<String> windows = DriverFactory.getDriver().getWindowHandles();
//		
//		for(String window : windows)
//		{
//			if(!window.equals(parentWindow))
//			{
//				DriverFactory.getDriver().switchTo().window(window);
//				
//				System.out.println(DriverFactory.getDriver().getPageSource());
//				
//				DriverFactory.getDriver().close();
//			}
//		}
//		DriverFactory.getDriver().switchTo().window(parentWindow);
//		
//		
//		
//	}
	
	@Test
	
	public void jsFunctions()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/browser-windows");
		
		String parentWindow = DriverFactory.getDriver().getWindowHandle();
		
		windowHandles.jsClickOnNewTab();
		
		utils.JSExecutorPage.scrollToTop();
		
		utils.JSExecutorPage.scrollToBottom();
		
		DriverFactory.getDriver().switchTo().window(parentWindow);
		
		windowHandles.jsScrollToElement();
		
		
	}
	
	
}
