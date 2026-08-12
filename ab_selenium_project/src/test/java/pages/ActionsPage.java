package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import factory.DriverFactory;

public class ActionsPage {
	
	private By doubleClick = By.id("doubleClickBtn");
	
	private By rightClick = By.id("rightClickBtn");
	
	private By firstName = By.id("userName");
	
	private By email = By.id("userEmail");
	
	private By currentAddress = By.xpath("//textarea[@id='currentAddress']");
	
	private By submit = By.id("submit");
	
	
	
	
	public void hoverOnDoubleClickButton()
	{
		WebElement element = DriverFactory.getDriver().findElement(doubleClick);
		Actions action = new Actions(DriverFactory.getDriver());
		action.moveToElement(element).perform();
	}
	
	public void doubleClickButton()
	{
		WebElement element = DriverFactory.getDriver().findElement(doubleClick);
		Actions action = new Actions(DriverFactory.getDriver());
		action.doubleClick(element).perform();
	}
	
	public void rightClickButton()
	{
		WebElement element = DriverFactory.getDriver().findElement(rightClick);
		Actions action = new Actions(DriverFactory.getDriver());
		action.contextClick(element).perform();
	}
	
	public void formFill()
	{
		WebElement element = DriverFactory.getDriver().findElement(firstName);
		Actions action = new Actions(DriverFactory.getDriver());
		action.click(element).sendKeys("abishek").perform();
		action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).perform();
		action.click(element).keyDown(Keys.SHIFT).sendKeys("a").sendKeys("bishek").perform();
		action.sendKeys(Keys.TAB).perform();
		
		WebElement emailElement = DriverFactory.getDriver().findElement(email);
		action.click(emailElement).sendKeys("abishek@gmail.com").perform();
		
		action.sendKeys(Keys.TAB).perform();
		
		WebElement addressElement = DriverFactory.getDriver().findElement(currentAddress);
		action.click(addressElement).sendKeys("Cbe , 12 , Chennai").keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
			.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL)
			.sendKeys(Keys.TAB)
			.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL)
			.perform();
		
		WebElement submitElement = DriverFactory.getDriver().findElement(submit);
		action.click(submitElement);
		
		
		
	}
	
	

}
