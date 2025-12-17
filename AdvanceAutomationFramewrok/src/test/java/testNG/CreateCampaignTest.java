package testNG;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.comcast.crm.objectRepository.CreateCampaignPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.genericUtilities.BaseClass;
import com.comcast.genericUtilities.ExcelUtilities;
import com.comcast.genericUtilities.JavaUtility;
import com.comcast.genericUtilities.PropertiesFileUtility;
import com.comcast.genericUtilities.WebDriverUtility;

@Listeners(com.comcast.crm.listernersUtility.Listeners.class)
public class CreateCampaignTest extends BaseClass {
		
	@Test(groups = "Smoke")
	public void createCampaignWithMandatoryFields() throws Throwable {	
	
		JavaUtility jlib=new JavaUtility();
		String ranString=jlib.getRandomString();
		
		// Reading Data from Excel Sheet
		String campName = elib.toReadDataFromExcel(EXCEL_PATH_CAMPAIGN,"Campaign", 1, 0);
		String tarSize = elib.toReadDataFromExcel(EXCEL_PATH_CAMPAIGN,"Campaign", 1, 1);
		
		
		String campNameModified= campName+ranString;
		
		// Clicking on the create Campaign Button in the home page
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaignbtn().click();
		// Creating the object of CreateCampaign page and Creating a campaign with
		// Mandatory Fields
		CreateCampaignPage cp = new CreateCampaignPage(driver);
		cp.createCampaignWithMandatoryDetails(campNameModified, tarSize);
		// Verify the toast msg
		hp.verifyMsgCampaign(driver, campNameModified);
		}

	
	@Test(groups = "Regression")
	public void createCampaignWithStatus() throws Throwable 
	{
		
		JavaUtility jlib=new JavaUtility();
		String ranString=jlib.getRandomString();
		
		// Reading the data from excel Sheet
		String campName = elib.toReadDataFromExcel(EXCEL_PATH_CAMPAIGN,"Campaign", 1, 0);
		String tarSize = elib.toReadDataFromExcel(EXCEL_PATH_CAMPAIGN,"Campaign", 1, 1);
		String reqDate = jlib.toGetRequiredDate(30);
		String status = flib.toReadDataFromPropertiesFile(PROP_PATH,"Status");
		String tarAud = flib.toReadDataFromPropertiesFile(PROP_PATH,"tarAudience");
	
		
		String campNameModified2=campName + ranString;
		
		// Clicking on the create Campaign Button in the home page
	HomePage hp = new HomePage(driver);
	hp.getCreateCampaignbtn().click();
	
	// Creating the object of CreateCampaign page and Creating a campaign with
	// Status Fields
		
	CreateCampaignPage cp = new CreateCampaignPage(driver);
	cp.createCampaignWithTarAud(campNameModified2, status, tarSize, reqDate, tarAud);
		
		// Verify the toast msg
	hp.verifyMsgCampaign(driver, campNameModified2);
	
	}
	
	@Test(groups = "Integration")
	 public void createCampaignWithExpectedCloseDate() throws Throwable
	 {
		
		JavaUtility jlib=new JavaUtility();
		String ranString=jlib.getRandomString();
		
		// Reading Data from Excel Sheet
		String campName = elib.toReadDataFromExcel(EXCEL_PATH_CAMPAIGN,"Campaign", 1, 0);
		String tarSize = elib.toReadDataFromExcel(EXCEL_PATH_CAMPAIGN,"Campaign", 1, 1);
		// Get the Date
		String reqDate = jlib.toGetRequiredDate(30);
				
		String campNameModified3=campName + ranString;
	
		// Clicking on the create Campaign Button in the home page
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaignbtn().click();
		// Creating the object of CreateCampaign page and Creating a campaign with
		// Mandatory Fields
		CreateCampaignPage cp = new CreateCampaignPage(driver);
    	cp.createCampaignWithCloseDate(campNameModified3, tarSize, reqDate);
		// Verify the toast msg
		hp.verifyMsgCampaign(driver, campNameModified3);
		
	 }
}
	

	


