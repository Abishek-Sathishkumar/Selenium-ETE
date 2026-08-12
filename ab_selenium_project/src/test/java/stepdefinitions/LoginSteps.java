package stepdefinitions;

import org.testng.Assert;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps {
	
	@Given("User launches SauceDemo application")
	public void launchApplication()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("sauceurl"));
	}
	
	@When("User enters valid credentials")
	public void enterCredentials()
	{
		LoginPage loginPage = new LoginPage();
		loginPage.login(ConfigReader.getProperty("username"),ConfigReader.getProperty("password"));
	}
	
	@When("User clicks login button")
	public void clickLoginButton()
	{
		//clicking login button is already covered in enter credentials
	}
	
	@Then("User should navigate to products page")
	public void verifyProductPage()
	{
		Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("inventory"));
	}

}
