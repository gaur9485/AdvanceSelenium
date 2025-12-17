package genericUtility;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.genericUtilities.BaseClass;
import com.comcast.genericUtilities.PropertiesFileUtility;

public class CreateCampaign extends BaseClass {
	
	public static void main(String[] args) throws Throwable {
		//Creating Object
		PropertiesFileUtility plib= new PropertiesFileUtility();
		
		//Reading the data from property file
		String BROWSER = plib.toReadDataFromPropertiesFile(PROP_PATH ,"browser");
		String URL = plib.toReadDataFromPropertiesFile(PROP_PATH,"url");
		String UN = plib.toReadDataFromPropertiesFile(PROP_PATH,"username");
		String PW = plib.toReadDataFromPropertiesFile(PROP_PATH,"pass");
		
		WebDriver driver = null;

		if (BROWSER.equals("edge"))
		{
			driver = new EdgeDriver();
		} 
		else if (BROWSER.equals("chrome")) 
		{
			ChromeOptions options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			options.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(options);
		} 
		else 
		{
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PW);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	}
	
	}


