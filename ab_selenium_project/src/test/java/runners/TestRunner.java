package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/resources/features",   //location of feature file
		glue= {
				"stepdefinitions",  //tells cucumber where to find stepdefinitions
				"hooks"  //tells cucumber where to find hooks
		},
		plugin= {
				"pretty",  //better console output
				"html:target/cucumber-report.html"  //HTML Report
		},
		monochrome = true  //makes console log readable
		)

public class TestRunner extends AbstractTestNGCucumberTests {

}
