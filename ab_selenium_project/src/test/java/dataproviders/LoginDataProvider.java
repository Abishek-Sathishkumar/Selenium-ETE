package dataproviders;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {
	
	@DataProvider(name="loginData")
	public Object[][] getLoginData() 
	{
		return new Object[][] {
				{
					"standard_user",
					"secret_sauce",
					true
				},
				
				{
					"locked_out_user",
					"secret_sauce",
					false
				},
				
				{
					"problem_user",
					"secret_sauce",
					true
				},
				
				{
					"performance_glitch_user",
					"secret_sauce",
					true
				}
				
				
				
		};
	}
	

}
