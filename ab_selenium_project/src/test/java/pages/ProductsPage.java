package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import factory.DriverFactory;
import utils.WaitUtils;

public class ProductsPage {

	//Locators 
	private By sortDropdown = By.className("product_sort_container");
	
	public void selectDropdownByText(String option)
	{
		WebElement dropdown = DriverFactory.getDriver().findElement(sortDropdown);
		WaitUtils.waitForVisiblity(dropdown);
		//Select class 
		Select select = new Select(dropdown);
		select.selectByVisibleText(option);
		
	}
	
	public void selectDropdownByIndex(int index)
	{
		WebElement dropdown = DriverFactory.getDriver().findElement(sortDropdown);
		WaitUtils.waitForVisiblity(dropdown);
		//Select class 
		Select select = new Select(dropdown);
		select.selectByIndex(index);
	}
	
	public void selectDropdownByValue(String value)
	{
		WebElement dropdown = DriverFactory.getDriver().findElement(sortDropdown);
		WaitUtils.waitForVisiblity(dropdown);
		//Select class 
		Select select = new Select(dropdown);
		select.selectByValue(value);
	}
	
	public String getSelectedOption()
	{
		Select dropD = new Select ( DriverFactory.getDriver().findElement(sortDropdown));
		return dropD.getFirstSelectedOption().getText();
	}
	
	public  void printAllOptions()
	{
		Select dropD = new Select ( DriverFactory.getDriver().findElement(sortDropdown));
		List<WebElement> allOptions = dropD.getOptions();
		
		for (WebElement singleOption : allOptions)
		{
			System.out.println("Options are : "+ singleOption.getText());
		}
		
	}
	
	
	
	
}
