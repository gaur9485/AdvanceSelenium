package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.comcast.crm.objectRepository.CreateProductPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.ProductPage;
import com.comcast.genericUtilities.BaseClass;
import com.comcast.genericUtilities.ExcelUtilities;
import com.comcast.genericUtilities.JavaUtility;
import com.comcast.genericUtilities.PropertiesFileUtility;
import com.comcast.genericUtilities.WebDriverUtility;

@Listeners(com.comcast.crm.listernersUtility.Listeners.class)
public class CreateProductTest extends BaseClass {
	
  @Test(groups = "Integration")
  public void createProductWithdetails() throws Throwable {
	  PropertiesFileUtility flib = new PropertiesFileUtility();
		ExcelUtilities elib = new ExcelUtilities();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();
			
		// Reading the data from properties Files
		//Reading the data from excel files
		String ProdName = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 0);
		String Catg = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 1);
		String Quan = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 2);
		String Price = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 3);
		String Vendor = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 4);
		// Random Number
		int ranNum = jlib.getRandomNumber();	
		String ProdNameModified = ProdName+ranNum;
			
		HomePage hp=new HomePage(driver);
		hp.getProductsLink().click();
		
		ProductPage pp=new ProductPage(driver);
		pp.getAddProductBtn().click();
		
		CreateProductPage cpp=new CreateProductPage(driver);
		cpp.createProductWithMandatoryDetails(ProdNameModified, Catg, Quan, Price, Vendor );
			
		//Capturing the toast msg
		hp.verifyMsgProduct(driver, ProdNameModified);
  }
}
