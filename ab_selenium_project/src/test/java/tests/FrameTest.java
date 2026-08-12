package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.FramePage;
import utils.ConfigReader;

public class FrameTest extends BaseTest {
	
	FramePage framePage ;
	
	@BeforeMethod
	
	public void initPage()
	{
		framePage = new FramePage();
	}
	
	@Test
	
	public void verifyFrames()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/frames");
		
		framePage.getFrameText();
	}
	
	@Test
	
	public void verifyNestedFrames()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/nestedframes");
		
		framePage.verifyNestedFrames();
	}
	
	

}
