package testNG;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.comcast.crm.objectRepository.ContactPage;
import com.comcast.crm.objectRepository.CreateContactPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.SelectCampaignPage;
import com.comcast.genericUtilities.BaseClass;
import com.comcast.genericUtilities.ExcelUtilities;
import com.comcast.genericUtilities.JavaUtility;
import com.comcast.genericUtilities.PropertiesFileUtility;
import com.comcast.genericUtilities.WebDriverUtility;

@Listeners(com.comcast.crm.listernersUtility.Listeners.class)
public class CreateContactTest extends BaseClass {


  @Test(groups = "Regression")
  public void createContactWithMandatoryDetails() throws Throwable {
	  
	// Creating objects of Utilities
		PropertiesFileUtility flib = new PropertiesFileUtility();
		ExcelUtilities elib = new ExcelUtilities();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		
		// Reading Data from Excel Sheet
		String orgName = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 0);
		String title = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 1);
		String contactName = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 2);
		String mobile = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 3);
		String searchInput = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 4);
		//String tarSize = elib.toReadDataFromExcel("Contact", 1, 5);
//conflict resolved	
String parentWindowId = driver.getWindowHandle();

long ranNum = jlib.getTenDigitRandomNumber();

String tenRanNum =String.valueOf(ranNum);

HomePage hp = new HomePage(driver);
hp.getContactLink().click();

ContactPage cp=new ContactPage(driver);
cp.getCreateContactbtn().click();

CreateContactPage ccp=new CreateContactPage(driver);
ccp.createContactWithMandatory(orgName, title, contactName, tenRanNum);

wlib.switchToChildWindow(driver);

SelectCampaignPage scp=new SelectCampaignPage(driver);
scp.getSearchTf().sendKeys(searchInput);
scp.getSelBtn().click();

wlib.switchToParentWindow(driver, parentWindowId);

ccp.getCreConBtn().click();
//<<<<<<< HEAD
//=======
//conflict from github
//>>>>>>> branch 'master' of https://github.com/gaur9485/AdvanceSelenium
// Capturing the toast msg
 hp.verifyMsgContact(driver, contactName);
  }
  }

