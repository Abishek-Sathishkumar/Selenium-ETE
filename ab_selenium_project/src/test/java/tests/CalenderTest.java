package tests;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.CalendarPage;
import utils.ConfigReader;
import utils.Screenshots;

public class CalenderTest extends BaseTest {
	
	CalendarPage calendarPage ;
	
	@BeforeMethod
	public void initPage()
	{
		calendarPage = new CalendarPage();
	}
	
	@Test
	
	public void verifyCalendar() throws IOException
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/date-picker");
		
		calendarPage.openCalendar();
		
		calendarPage.selectDate("December", "2027", "25");
		
		Screenshots.takeScreenshot("CalendarPage");
	}

}
