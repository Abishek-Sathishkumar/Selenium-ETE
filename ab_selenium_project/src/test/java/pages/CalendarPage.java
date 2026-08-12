package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import factory.DriverFactory;

public class CalendarPage {
	
	private By dateInput = By.id("datePickerMonthYearInput");
	
	private By month = By.className("react-datepicker__month-select");
	
	private By year = By.className("react-datepicker__year-select");
	
	public void openCalendar()
	{
		DriverFactory.getDriver().findElement(dateInput).click();
	}
	
	public void selectDate(String monthName , String yearValue , String day)
	{
		Select monthDropdown = new Select(DriverFactory.getDriver().findElement(month));
		
		monthDropdown.selectByVisibleText(monthName);
		
		Select yearDropdown = new Select(DriverFactory.getDriver().findElement(year));
		
		yearDropdown.selectByVisibleText(yearValue);
		
		DriverFactory.getDriver().findElement(By.xpath("//div[contains(@class,'react-datepicker__day') and text()='" + day +"']")).click();
	}

}
