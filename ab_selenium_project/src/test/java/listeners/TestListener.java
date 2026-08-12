package listeners;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.ExtentManager;
import utils.Screenshots;

public class TestListener implements ITestListener{
	
	private static ExtentReports extent = ExtentManager.getExtent();
	
	private static ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result)
	{
		test = extent.createTest(result.getName());
		System.out.println(result.getName()+" Started ");
	}
	
	@Override
	public void onTestSuccess(ITestResult result)
	{
		test.log(Status.PASS, "Test Passed");
		System.out.println(result.getName()+" Passed ");
	}
	
	@Override
	public void onTestFailure(ITestResult result) 
	{
		
		String path = Screenshots.takeScreenshot(result.getName());
		
		test.addScreenCaptureFromPath(path);
		
		test.log(Status.FAIL, "Test Failed");
		
		System.out.println(result.getName()+" Failed ");
	}
	
	@Override
	public void onTestSkipped(ITestResult result)
	{
		test.log(Status.SKIP, "Test Skipped");
		System.out.println(result.getName()+" Skipped ");
	}
	
	@Override
	public void onFinish(ITestContext context)
	{
		extent.flush();
		System.out.println("Execution Completed");
	}
	

}
