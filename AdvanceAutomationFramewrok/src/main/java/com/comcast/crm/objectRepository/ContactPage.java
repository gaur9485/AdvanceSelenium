package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	
	WebDriver driver;
	
	//initialization
	public ContactPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	//declaration
	
	@FindBy(xpath = "//span[.='Create Contact']")
	private WebElement createContactbtn;
	
	
	//generating getters

	public WebDriver getDriver() {
		return driver;
	}


	public WebElement getCreateContactbtn() {
		return createContactbtn;
	}
	
	
	
	
	
	
	
}
