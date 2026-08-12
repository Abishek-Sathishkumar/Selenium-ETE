package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import factory.DriverFactory;
import utils.WaitUtils;

public class LoginPage {

	//Locators
	
	private By userName = By.id("user-name");
	
	private By passWord = By.id("password");
	
	private By loginBtn = By.id("login-button");
	
	private By errorMsg = By.cssSelector("[data-test='error']");
	
	//Actions like entering , clicking 
	
	public void enterUserName(String username)
	{
		WebElement userNameField = DriverFactory.getDriver().findElement(userName);
		WaitUtils.waitForVisiblity(userNameField);
		WaitUtils.waitForClickable(userNameField);
		userNameField.clear();
		userNameField.sendKeys(username);
		
	}
	
	public void enterPassword(String password)
	{
		WebElement passwordField = DriverFactory.getDriver().findElement(passWord);
		WaitUtils.waitForVisiblity(passwordField);
		WaitUtils.waitForClickable(passwordField);
		passwordField.clear();
		passwordField.sendKeys(password);
	}
	
	public void clickLogin()
	{
		WebElement loginClick= DriverFactory.getDriver().findElement(loginBtn);
		WaitUtils.waitForVisiblity(loginClick);
		WaitUtils.waitForClickable(loginClick);
		loginClick.click();
	}
	
	public void login(String username , String password)
	{
		enterUserName(username);
		enterPassword(password);
		clickLogin();
	}
	
	public String getErrorMsg()
	{
		return DriverFactory.getDriver().findElement(errorMsg).getText();
	}
	
}
