package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.AlertPage;
import utils.ConfigReader;
import utils.WaitUtils;

public class AlertTest extends BaseTest {
	
	AlertPage alertPage;
	
	@BeforeMethod
	public void initPage()
	{
		alertPage = new AlertPage();
	}
	
	@Test
	public void verifyAlerts()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl" )+ "/alerts") ;
		
		alertPage.clickSimpleAlert();
		
		Alert alert = DriverFactory.getDriver().switchTo().alert();
		
		System.out.println(alert.getText());
		
		alert.accept();
		
		//TimeAlert
		
		alertPage.clickTimeAlert();
		
		WaitUtils.getWait().until(ExpectedConditions.alertIsPresent());
		
		System.out.println(alert.getText());
		
		alert.accept();
		
		// Confirmation Alert - Ok 
		
		alertPage.confirmAlert();
		
		System.out.println(alert.getText());
		
		alert.accept();
		
		// Cancel
		
		alertPage.confirmAlert();
		
		System.out.println(alert.getText());
		
		alert.dismiss();
		
		//promptAlert
		
		alertPage.promptAlert();
		
		alert.sendKeys("Abishek");
		
		alert.accept();
		
		
	}

}
