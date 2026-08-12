package hooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before
	public void setup()
	{
		DriverFactory.initBrowser("chrome");
		System.out.println("Before Scenario");
	}
	
	@After
	public void tearDown()
	{
		DriverFactory.quitDriver();
		System.out.println("After Scenario");
	}

}
