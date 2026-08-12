package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.WebTablePage;
import utils.ConfigReader;

public class WebTableTest extends BaseTest {
	
	WebTablePage webTablePage;
	
	@BeforeMethod
	public void initPage()
	{
		webTablePage = new WebTablePage();
	}
	
	@Test
	
	public void verifyTableBasics()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/webtables");
		
		System.out.println("Rows" + webTablePage.getRowCount());
		System.out.println("Cols" +  webTablePage.getColsCount());
		
		webTablePage.printAllRows();
		webTablePage.printAllCols();
		
		String salary = webTablePage.getSalaryByName("Cierra");
		
		System.out.println("Salary : " + salary);
		
		webTablePage.clickEdit("Cierra");
		
		webTablePage.deleteEmployee("Alden");
		
		webTablePage.addEmployee();
		
		webTablePage.dataCheck("Abishek");
		
		
	}

}
