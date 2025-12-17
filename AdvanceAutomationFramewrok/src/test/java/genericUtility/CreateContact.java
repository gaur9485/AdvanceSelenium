package genericUtility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.genericUtilities.BaseClass;
import com.comcast.genericUtilities.ExcelUtilities;
import com.comcast.genericUtilities.JavaUtility;
import com.comcast.genericUtilities.PropertiesFileUtility;
import com.comcast.genericUtilities.WebDriverUtility;

public class CreateContact extends BaseClass {
	
	public static void main(String[] args) throws Throwable {
		
		// Creating objects of Utilities
				PropertiesFileUtility flib = new PropertiesFileUtility();
				ExcelUtilities elib = new ExcelUtilities();
				JavaUtility jlib = new JavaUtility();
				WebDriverUtility wlib=new WebDriverUtility();
				
				
				// Reading Data from Properties Sheet
				String BROWSER = flib.toReadDataFromPropertiesFile(PROP_PATH,"browser");
				String URL = flib.toReadDataFromPropertiesFile(PROP_PATH,"url");
				String UN = flib.toReadDataFromPropertiesFile(PROP_PATH,"username");
				String PW = flib.toReadDataFromPropertiesFile(PROP_PATH,"pass");
				
				
				// Reading Data from Excel Sheet
				String orgName = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 0);
				String title = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 1);
				String contactName = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 2);
				String mobile = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 3);
				String searchInput = elib.toReadDataFromExcel(EXCEL_PATH_CONTACT,"Contact", 1, 4);
				//String tarSize = elib.toReadDataFromExcel("Contact", 1, 5);
				
				WebDriver driver=null;
				
				if (BROWSER.contains("chrome")) {
					driver = new ChromeDriver();
					} else if (BROWSER.contains("edge")) {
					//WebDriverManager.edgedriver().setup();
					driver = new EdgeDriver();
					} else {
					driver = new FirefoxDriver();
					}
				
		wlib.toMaximize(driver);
		wlib.waitForPageToLoad(driver);
		driver.get(URL);
		String parentWindowId = driver.getWindowHandle();
		
		int ranNum = jlib.getRandomNumber();
		
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PW);	
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		
		driver.findElement(By.name("organizationName")).sendKeys(orgName);
		driver.findElement(By.name("title")).sendKeys(title);
		driver.findElement(By.name("contactName")).sendKeys(contactName);
		driver.findElement(By.name("mobile")).sendKeys(mobile+ranNum);
		driver.findElement(By.xpath("//label[text()='Campaign']/..//*[name()='svg']")).click();
		
		//Set<String> allWindowIds = driver.getWindowHandles();
		
		//allWindowIds.remove(parentWindowId);
		
		//for(String wi:allWindowIds)
		//{
			//driver.switchTo().window(wi);
			wlib.switchToChildWindow(driver);
		//}	
		driver.findElement(By.id("search-input")).sendKeys(searchInput);
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		
		//driver.switchTo().window(parentWindowId);
		wlib.switchToParentWindow(driver, parentWindowId);
		driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
		
		// Capturing the toast msg
				WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
//				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//				wait.until(ExpectedConditions.visibilityOf(toastmsg));
				
				wlib.waitForVisibilityOfElement(driver, toastmsg);
				
				// Verifying the toast Msg
				String msg = toastmsg.getText();
				if (msg.contains(contactName)) {
				System.out.println(contactName + "===" + "Contact Verified and created");
				} else {
				System.out.println("Contact not verified");
				}
				Thread.sleep(1000);
				driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		
		// Logging Out of the Application
				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
				wlib.mouseHoverOnWebelemment(driver, icon);
				WebElement logout = driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
				logout.click();
				driver.quit();
		
		
	}

}
