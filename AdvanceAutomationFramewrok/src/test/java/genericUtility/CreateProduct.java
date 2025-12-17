package genericUtility;

import java.time.Duration;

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

public class CreateProduct extends BaseClass {
	
	public static void main(String[] args) throws Throwable {
		
		// Creating objects of Utilities
				PropertiesFileUtility flib = new PropertiesFileUtility();
				ExcelUtilities elib = new ExcelUtilities();
				JavaUtility jlib = new JavaUtility();
				WebDriverUtility wlib = new WebDriverUtility();
				
				
				// Reading the data from properties Files
				String BROWSER = flib.toReadDataFromPropertiesFile(PROP_PATH,"browser");
				String URL = flib.toReadDataFromPropertiesFile(PROP_PATH,"url");
				String UN = flib.toReadDataFromPropertiesFile(PROP_PATH,"un");
				String PW = flib.toReadDataFromPropertiesFile(PROP_PATH,"pw");
				
				
				//Reading the data from excel files
				String ProdName = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 0);
				String Drop1 = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 1);
				String Quan = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 2);
				String Price = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 3);
				String Drop2 = elib.toReadDataFromExcel(EXCEL_PATH_PRODUCT,"Product", 1, 4);
				// Random Number
				int ranNum = jlib.getRandomNumber();
				
				WebDriver driver = null;
				if (BROWSER.contains("chrome")) {
				driver = new ChromeDriver();
				} else if (BROWSER.contains("edge")) {
				//WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				} else {
				driver = new EdgeDriver();
				}
				wlib.toMaximize(driver);
				wlib.waitForPageToLoad(driver);
				//driver.manage().window().maximize();
				//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get(URL);
				driver.findElement(By.id("username")).sendKeys(UN);
				driver.findElement(By.id("inputPassword")).sendKeys(PW);
				driver.findElement(By.xpath("//button[.='Sign In']")).click();
				driver.findElement(By.linkText("Products")).click();
				driver.findElement(By.xpath("//span[.='Add Product']")).click();
				driver.findElement(By.name("productName")).sendKeys(ProdName + ranNum);
				driver.findElement(By.name("productCategory")).sendKeys(Drop1);
				driver.findElement(By.name("quantity")).sendKeys(Quan);
				WebElement price = driver.findElement(By.name("price"));
				price.clear();
				price.sendKeys(Price);
				driver.findElement(By.name("vendorId")).sendKeys(Drop2);
				driver.findElement(By.xpath("//button[.='Add']")).click();
				// Capturing the toast msg
				WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
//				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//				wait.until(ExpectedConditions.visibilityOf(toastmsg));
				wlib.waitForVisibilityOfElement(driver, toastmsg);
				// Verifying the toast Msg
				String msg = toastmsg.getText();
				if (msg.contains(ProdName)) {
				System.out.println((ProdName + ranNum) + "===" + "Product Verified and created");
				} else {
				System.out.println("Product not verified");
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
