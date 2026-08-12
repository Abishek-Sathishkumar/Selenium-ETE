package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataproviders.LoginDataProvider;
import factory.DriverFactory;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {
	
	LoginPage loginPage = new LoginPage();
	ProductsPage prdPage = new ProductsPage();
	
//	@Test
//	
//	
//	public void verifyValidLogin()
//	{
//		
//		
//		loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password") );
//		
//		Assert.assertTrue(
//				DriverFactory.getDriver().getCurrentUrl().contains("inventory"));
//		
//	}
//	
//	@Test
//	
//	public void verifyInvalidLogin()
//	{
//		loginPage.login("abc", "123");
//		
//		Assert.assertTrue(false, loginPage.getErrorMsg());
//	}
	
	@Test(dataProvider="loginData",dataProviderClass=LoginDataProvider.class)
	
	public void verifyLoginDP(String username,String password,boolean expectedResult)
	{
		loginPage.login(username, password);
		
		if(expectedResult)
		{
			Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("inventory"));
		}
		else {
			Assert.assertTrue(loginPage.getErrorMsg().contains("locked out"));
		}
	}
	
	@Test
	
	public void verifyDropdown()
	{
		loginPage.login("standard_user", "secret_sauce");
		prdPage.selectDropdownByText("Price (low to high)");
		Assert.assertEquals(prdPage.getSelectedOption(),"Price (low to high)");
		
		//scenario 2
		prdPage.selectDropdownByValue("az");
		Assert.assertEquals(prdPage.getSelectedOption(), "Name (A to Z)");
		
		//Scenario 3 
		prdPage.selectDropdownByIndex(2);
		Assert.assertEquals(prdPage.getSelectedOption(), "Price (low to high)");
		
		//getOptions
		
		prdPage.printAllOptions();
		
	}
	
	
	

}
