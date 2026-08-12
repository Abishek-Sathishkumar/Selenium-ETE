package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import factory.DriverFactory;

public class WebTablePage {
	
	private By row = By.xpath("//table/tbody/tr");
	
	private By cols = By.xpath("//table/thead/tr/th");
	
	private By employeeNames = By.xpath("//table/tbody/tr/td[1]");
	
	private By firstName = By.id("firstName");
	
	private By lastName = By.id("lastName");
	
	private By email = By.id("userEmail");
	
	private By age = By.id("age");
	
	private By salary = By.id("salary");
	
	private By dept = By.id("department");
	
	private By submit = By.id("submit");
	
//	String firstNameValue = "Abishek";
//	String lastNameValue = "S";
//	int Age = 20;
//	String emailvalue = "abishek@gmail.com";
//	int salaryValue = 10000;
//	String deptValue = "CS";
	
	
	
	
	
	
	public int getRowCount()
	{
		return DriverFactory.getDriver().findElements(row).size();
	}
	
	public int getColsCount()
	{
		return DriverFactory.getDriver().findElements(cols).size();
	}
	
	public void printAllRows()
	{
		List<WebElement> allRows = DriverFactory.getDriver().findElements(row);
		
		for (WebElement row : allRows)
		{
			System.out.println(row.getText());
		}
	}
	
	public void printAllCols()
	{
		List<WebElement> allCols = DriverFactory.getDriver().findElements(cols);
		
		for(WebElement col : allCols)
		{
			System.out.println(col.getText());
		}
	}
	
	public String getSalaryByName(String employeeName)
	{
		List<WebElement> names = DriverFactory.getDriver().findElements(employeeNames);
		
		for (WebElement name : names)
		{
			if(name.getText().equals(employeeName))
			{
				return DriverFactory.getDriver().findElement(By.xpath("//td[text()='" + employeeName + "']/following-sibling::td[4]")).getText();
			}
		}
		return null;
	}
	
	public void clickEdit(String employeeName)
	{
		DriverFactory.getDriver().findElement(By.xpath("//td[text()='" + employeeName + "']/parent::tr//span[@title='Edit']")).click();
		DriverFactory.getDriver().findElement(age).clear();
		DriverFactory.getDriver().findElement(age).sendKeys("25");
		DriverFactory.getDriver().findElement(submit).click();
		
		
	}
	
	public void deleteEmployee(String employeeName )
	{
		DriverFactory.getDriver().findElement(By.xpath("//td[text()='" + employeeName + "']/parent::tr//span[@title='Delete']")).click();
	}
	
	public void addEmployee()
	{
		DriverFactory.getDriver().findElement(By.id("addNewRecordButton")).click();
		DriverFactory.getDriver().findElement(firstName).sendKeys("Abishek");
		DriverFactory.getDriver().findElement(lastName).sendKeys("S");
		DriverFactory.getDriver().findElement(email).sendKeys("abishek@gmail.com");
		DriverFactory.getDriver().findElement(age).sendKeys("20");
		DriverFactory.getDriver().findElement(dept).sendKeys("CS");
		DriverFactory.getDriver().findElement(submit).click();
	}
	
	public boolean dataCheck(String employeeName)
	{
		List<WebElement> names = DriverFactory.getDriver().findElements(employeeNames);
		
		for (WebElement name : names)
		{
			if(name.getText().equals(employeeName))
			{
				return true;
			}
		}
		return false;
	}
	{
		
	}
	

}
