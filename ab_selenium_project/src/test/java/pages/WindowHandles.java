package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import factory.DriverFactory;

public class WindowHandles {
	
	private By newTabBtn = By.id("tabButton");
	
	private By newWindowBtn = By.id("windowButton");
	
	private By newWindowMsgBtn = By.id("messageWindowButton");
	
	public void clickNewTab()
	{
		DriverFactory.getDriver().findElement(newTabBtn).click();
	}
	
	public void clickNewWindow()
	{
		DriverFactory.getDriver().findElement(newWindowBtn).click();
	}
	
	public void clickNewWindowMsg()
	{
		DriverFactory.getDriver().findElement(newWindowMsgBtn).click();
	}
	
	public void jsClickOnNewTab()
	{
		WebElement element = DriverFactory.getDriver().findElement(newTabBtn);
		
		utils.JSExecutorPage.jsClick(element);
		
	}
	
	public void jsScrollToElement()
	{
//		WebElement element = DriverFactory.getDriver().findElement(newTabBtn);
		
		utils.JSExecutorPage.scrollToElement(newTabBtn);
	}
	
	

}
