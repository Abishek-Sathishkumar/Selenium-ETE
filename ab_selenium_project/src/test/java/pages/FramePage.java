package pages;

import org.openqa.selenium.By;

import factory.DriverFactory;

public class FramePage {
	
	private By parentFrame = By.id("frame1");
	
	private By heading =  By.id("sampleHeading");
	
	private By parentText = By.tagName("body");
	
	private By childFrame = By.tagName("iframe");
	
	private By childText = By.tagName("p");
	
//	private By frame2 = By.id("frame2");
	
	public String getFrameText()
	{
		DriverFactory.getDriver().switchTo().frame(DriverFactory.getDriver().findElement(parentFrame));
		
		String text = DriverFactory.getDriver().findElement(heading).getText();
		
		DriverFactory.getDriver().switchTo().defaultContent();
		
		return text;
	}
	
	public void verifyNestedFrames()
	{
		DriverFactory.getDriver().switchTo().frame(DriverFactory.getDriver().findElement(parentFrame));
		
		System.out.println("Parent text" + DriverFactory.getDriver().findElement(parentText).getText());
		
		//Switch to child Frame 
		
		DriverFactory.getDriver().switchTo().frame(DriverFactory.getDriver().findElement(childFrame));
		
		System.out.println("Child Text" + DriverFactory.getDriver().findElement(childText).getText());
		
		//Move back to parent 
		
		DriverFactory.getDriver().switchTo().parentFrame();
		
		//move to main page 
		
		DriverFactory.getDriver().switchTo().defaultContent();
	}
	
	
	
	
	
	
	

}
