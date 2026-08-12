package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.FormElementPage;
import utils.ConfigReader;

public class FormElementTest extends BaseTest {
	
	FormElementPage formPage;
	
	@BeforeMethod
	public void initPage()
	{
		formPage= new FormElementPage();
	}
	
	
	@Test
	public void verifyCheckBox()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+ "/checkbox");
		
		formPage.selectHomeCheck();
		
		List<String> selectedValues = formPage.getSelectedCheckbox();
		
		Assert.assertTrue(selectedValues.contains("home"), "home is not selected");
		
		formPage.unSelectHomeCheck();
		
		formPage.expandHome();
		
		formPage.selectDesktopCheck();
		
		formPage.isDesktopCheckBoxSelected();
		
		selectedValues = formPage.getSelectedCheckbox();
		
		Assert.assertTrue(selectedValues.contains("desktop"), "DeskTop is not selected");
		
		System.out.println("Selected Values :"+ selectedValues);
	}
	
	@Test
	
	public void verifyRadioBtn()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/radio-button");
		
		formPage.selectYesRadio();
		
		Assert.assertEquals(formPage.getSelectedRadio(), "Yes");
		
		formPage.selectImpressiveRadio();
		
		Assert.assertEquals(formPage.getSelectedRadio(), "Impressive");
		
		Assert.assertTrue(formPage.noRadioDisabled(),"No radio button should be disabled");
	}
	
	

}
