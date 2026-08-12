package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import factory.DriverFactory;
import pages.FileUpload;
import utils.ConfigReader;
import utils.WaitUtils;

public class FileUploadTest extends BaseTest {
	
	FileUpload fileUpload;
	
	@BeforeMethod
	public void initPage()
	{
		fileUpload = new FileUpload();
	}
	
	@Test
	
	public void verifyFileUpload()
	{
		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/upload-download");
		
		String filePath = "C:\\Users\\ACER\\Downloads\\loginData.xlsx";
		
		fileUpload.uploadFile(filePath);
		
		Assert.assertTrue(fileUpload.getUploadedFileName().contains("loginData.xlsx"));
	}
	
//	@Test
//	
//	public void verifyDownload() throws InterruptedException
//	{
//		DriverFactory.getDriver().get(ConfigReader.getProperty("demourl")+"/upload-download");
//		
//		fileUpload.clickDownload();
//		
//		Thread.sleep(3000);
//		
//		Assert.assertTrue(fileUpload.isFileDownloaded("sampleFile.jpeg"),"File Not Download");
//	}

}
