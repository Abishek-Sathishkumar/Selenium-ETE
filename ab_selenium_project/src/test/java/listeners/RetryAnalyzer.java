package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

//To add in testNg we need Retry listener otherwise we need to mention in @Test(retryAnalyzer = RetryAnalyzer.class) in each test

public class RetryAnalyzer implements IRetryAnalyzer {
	
	private int count = 0;
	private final int maxRetry = 2;
	
	@Override
	public boolean retry(ITestResult result)
	{
		if(count < maxRetry)
		{
			count++;
			System.out.println("Retrying"+ result.getName() + "attempt" + count);
			return true;
		}
		
		return false;
	}

}
