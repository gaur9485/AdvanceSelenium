package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.genericUtilities.WebDriverUtility;

public class LoginPage extends WebDriverUtility {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}
	
	@FindAll({@FindBy(id="username"), @FindBy(name="username")})
	private WebElement username;
	
	@FindBy(id="inputPassword")
	private WebElement password;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement loginbtn;
	
	
	//generating getters

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	
	//Logic
	
	public void LoginToApp(String un, String pw) 
	{ 
		username.sendKeys(un); 
		password.sendKeys(pw); 
		loginbtn.click(); 
    }
	


}