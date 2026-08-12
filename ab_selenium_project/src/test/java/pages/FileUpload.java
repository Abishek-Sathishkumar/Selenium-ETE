package pages;

import java.io.File;

import org.openqa.selenium.By;

import factory.DriverFactory;

public class FileUpload {
	
	private By uploadBtn = By.id("uploadFile");
	
	private By uploadedFile = By.id("uploadedFilePath");
	
	private By downloadBtn = By.id("downloadButton");
	
	public void uploadFile(String filePath)
	{
		DriverFactory.getDriver().findElement(uploadBtn).sendKeys(filePath);
		
	}
	
	public String getUploadedFileName()
	{
		return DriverFactory.getDriver().findElement(uploadedFile).getText();
	}
	
	public void clickDownload()
	{
		DriverFactory.getDriver().findElement(downloadBtn).click();
	}
	
	public boolean isFileDownloaded(String fileName)
	{
		String downloadPath=System.getProperty("user.home"+"\\Downloads\\");
		
		File file = new File(downloadPath + fileName);
		
		return file.exists();
	}

}
