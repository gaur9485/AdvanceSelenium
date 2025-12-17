package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.genericUtilities.WebDriverUtility;

public class ProductPage {
	
WebDriver driver;
	
	public ProductPage(WebDriver driver)
	{
		this.driver=driver;	
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//span[.='Add Product']")
	private WebElement addProductBtn;
	
	

	public WebDriver getDriver() {
		return driver;
	}



	public WebElement getAddProductBtn() {
		return addProductBtn;
	}

	

}
