package com.comcast.genericUtilities;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.LoginPage;

public class BaseClass implements IautoConstant {
	
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	public PropertiesFileUtility flib = new PropertiesFileUtility();
	public ExcelUtilities elib = new ExcelUtilities();
	public JavaUtility jlib = new JavaUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	
	@BeforeSuite(groups = {"Smoke","Regression", "Integration"})
	public void beforeSuite() {
	Reporter.log("Establisihing DataBase connection", true);
	}
	
	@BeforeTest(groups = {"Smoke","Regression", "Integration"})
	public void beforeTest() {
	Reporter.log("Pre-Conditions", true);
	}
	
	//@Parameters("browser")
	@BeforeClass(groups = {"Smoke","Regression", "Integration"})
	public void beforeClass() throws Throwable {
	String BROWSER = flib.toReadDataFromPropertiesFile(PROP_PATH, "browser");
	if (BROWSER.contains("chrome")) {
	ChromeOptions
	options = new ChromeOptions();
	Map<String, Object> prefs = new HashMap<>();
	prefs.put("profile.password_manager_leak_detection", false);
	options.setExperimentalOption("prefs", prefs);
	driver = new ChromeDriver(options);
	} else if (BROWSER.contains("edge")) {
	// WebDriverManager.edgedriver().setup();
	driver = new EdgeDriver();
	} else {
	driver = new FirefoxDriver();
	}
	
	sdriver = driver;//Passing driver ref to static variable
	
	wlib.toMaximize(driver);
	wlib.waitForPageToLoad(driver);
	System.out.println("Browser Launched");
	
	}
	
	@BeforeMethod(groups = {"Smoke","Regression", "Integration"})
	public void beforeMethod() throws Throwable {
	String URL = flib.toReadDataFromPropertiesFile(PROP_PATH,"url");
	String UN = flib.toReadDataFromPropertiesFile(PROP_PATH,"un");
	String PW = flib.toReadDataFromPropertiesFile(PROP_PATH,"pw");
	driver.get(URL);
	LoginPage lp = new LoginPage(driver);
	lp.LoginToApp(UN, PW);
	Reporter.log("Login Done", true);
	}
	// ----> @Test Will be executed Here
	
	
	@AfterMethod(groups = {"Smoke","Regression", "Integration"})
	public void afterMethod() throws Throwable {
	HomePage hp = new HomePage(driver);
	hp.logOut(driver);
	Reporter.log("Logout done", true);
	}
	
	@AfterClass(groups = {"Smoke","Regression", "Integration"})
	public void AfterClass() {
	Reporter.log("closing browser", true);
	driver.quit();
	}
	
	@AfterTest(groups = {"Smoke","Regression", "Integration"})
	public void afterTest() {
	Reporter.log("Post Conditions", true);
	}
	
	@AfterSuite(groups = {"Smoke","Regression", "Integration"})
	public void afterSuite() {
	Reporter.log("Disconnect DB", true);
	}
	}