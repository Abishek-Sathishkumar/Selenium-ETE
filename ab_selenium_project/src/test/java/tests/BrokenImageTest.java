package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.BrokenImage;
import utils.ConfigReader;



public class BrokenImageTest extends BaseTest{
	
	BrokenImage brokenImg ;
	
	@BeforeMethod
	
	public void initPage()
	{
		brokenImg = new BrokenImage();
				
	}
	
	@Test
	
	public void verifyImages() throws Exception
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+ "/broken");
		
		brokenImg.verifyBrokenImages();
	}
	
	@Test
	
	public void verifyLinks() throws Exception
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+ "/broken");
		
		brokenImg.verifyLinkBroken();
	}

}
