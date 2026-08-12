package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.ActionsPage;
import utils.ConfigReader;

public class ActionsTest extends BaseTest {
	
	ActionsPage actionPage = new ActionsPage();
	
	@Test
	
	public void hoverExample()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+ "/buttons");
		
		actionPage.hoverOnDoubleClickButton();
		
	}
	
	@Test
	
	public void doubleClickExample()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+ "/buttons");
		
		actionPage.doubleClickButton();
	}
	
	@Test
	
	public void rightClickExample()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+ "/buttons");
		
		actionPage.rightClickButton();
	}
	
	@Test
	
	public void formFillingExample()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+ "/text-box");
		
		actionPage.formFill();
	}
	
	

}
