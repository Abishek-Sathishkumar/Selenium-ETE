package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import factory.DriverFactory;

public class FormElementPage {

	
	//older selenium they used Find by just to know we are using here . In modern frameworks they are using By only 
	
	@FindBy(xpath="//span[contains(@class,\"rc-tree-switcher\")]")
	private WebElement expandBtn;
	
	@FindBy(xpath="//span[contains(@aria-label,\"Select Home\")]")
	private WebElement homeCheckBox;
	
	@FindBy(xpath="//span[contains(@aria-label,\"Select Desktop\")]")
	private WebElement desktopCheckBox;
	
	@FindBy(xpath="//span[@class=\"text-success\"]")
	private List<WebElement> selectedCheckBox;
	
	private By yesRadio = By.xpath("//label[@for='yesRadio']");
	
	private By impressiveRadio = By.xpath("//label[@for='impressiveRadio']");
	
	private By selectedRadio = By.className("text-success");
	
	private By noRadio = By.id("noRadio");
	
	public FormElementPage()
	{
		PageFactory.initElements(DriverFactory.getDriver(), this);
	}
	
	public void selectHomeCheck()
	{
		
			homeCheckBox.click();
		
	}
	
	public boolean isHomeCheckBoxSelected()
	{
		return homeCheckBox.isSelected();
	}
	
	public void unSelectHomeCheck()
	{
		
			homeCheckBox.click();
		
	}
	
	public void expandHome()
	{
		expandBtn.click();
	}
	
	public void selectDesktopCheck()
	{
		
			desktopCheckBox.click();
		
	}
	
	public boolean isDesktopCheckBoxSelected()
	{
		return desktopCheckBox.isSelected();
	}
	
	public List<String> getSelectedCheckbox()
	{
		List<String> values = new ArrayList<>();
				{
			for (WebElement element : selectedCheckBox)
			{
				values.add(element.getText());
			}
			return values;
				}
	}
	
	public void selectYesRadio()
	{
		DriverFactory.getDriver().findElement(yesRadio).click();
	}
	
	public void selectImpressiveRadio()
	{
		
		DriverFactory.getDriver().findElement(impressiveRadio).click();
	}
	
	public String getSelectedRadio()
	{
		return DriverFactory.getDriver().findElement(selectedRadio).getText();
	}
	
	public boolean noRadioDisabled()
	{
		return !DriverFactory.getDriver().findElement(noRadio).isEnabled();
	}
	
	
	
}
