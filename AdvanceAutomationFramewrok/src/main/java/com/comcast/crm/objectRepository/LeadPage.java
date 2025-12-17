package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeadPage {
	
WebDriver driver;
	
	public LeadPage(WebDriver driver)
	{
		this.driver=driver;	
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//span[.='Create Lead']")
	private WebElement createContactbtn;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreateContactbtn() 
	{
		return createContactbtn;
	}

}
