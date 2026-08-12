package pages;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import factory.DriverFactory;

public class BrokenImage {
	
	
	public void verifyBrokenImages() throws Exception
	{
		List<WebElement> images = DriverFactory.getDriver().findElements(By.tagName("img"));
		
		for ( WebElement img : images)
		{
			String imageUrl = img.getAttribute("src");
			
			HttpURLConnection connection = (HttpURLConnection) new URL(imageUrl).openConnection();
			
			connection.setRequestMethod("HEAD");
			
			connection.connect();
			
			int responseCode = connection.getResponseCode();
			
			if(responseCode >= 400)
			{
				System.out.println("Broken Image" +imageUrl + " -> " + responseCode);
			}
			else
			{
				System.out.println("Valid Image" + imageUrl + " -> " + responseCode);
			}
			
			connection.disconnect();
		}
	}
	
	public void verifyLinkBroken() throws Exception
	{
		List<WebElement> brokenLinks = DriverFactory.getDriver().findElements(By.tagName("a"));
		
		for ( WebElement link : brokenLinks)
		{
			String linkUrl = link.getAttribute("href");
			
			HttpURLConnection connection = (HttpURLConnection)	new URL(linkUrl).openConnection();
			
			connection.setRequestMethod("HEAD");
			
			connection.connect();
			
			int responseCode = connection.getResponseCode();
			
			if(responseCode >= 400)
			{
				System.out.println("Broken Links "+ linkUrl + "->" + responseCode);
			}
			else
			{
				System.out.println("Valid Links "+ linkUrl + "->" + responseCode);
			}
			
			connection.disconnect();
			
		}
	}

}
