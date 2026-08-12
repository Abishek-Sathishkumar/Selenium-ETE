package pages;

import org.openqa.selenium.By;

import factory.DriverFactory;

public class AlertPage {
	
	private By simpleAlertBtn = By.id("alertButton");
	
	private By timeAlertBtn = By.id("timerAlertButton");
	
	private By confirmAlertBtn = By.id("confirmButton");
	
	private By promptAlertBtn = By.id("promtButton");
	
	public void clickSimpleAlert()
	{
		DriverFactory.getDriver().findElement(simpleAlertBtn).click();
	}
	
	public void clickTimeAlert()
	{
		DriverFactory.getDriver().findElement(timeAlertBtn).click();
	}
	
	public void confirmAlert()
	{
		DriverFactory.getDriver().findElement(confirmAlertBtn).click();
	}
	
	public void promptAlert()
	{
		DriverFactory.getDriver().findElement(promptAlertBtn).click();
	}

}
