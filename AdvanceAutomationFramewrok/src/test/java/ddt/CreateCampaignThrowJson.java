package ddt;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignThrowJson {
	
	public static void main(String[] args) throws IOException, ParseException, InterruptedException {
		
		FileReader fis = new FileReader("./src/test/resources/data/Json.json");
		
		//creating JSON Parse
		JSONParser jparse= new JSONParser();
		Object JavaObj = jparse.parse(fis);
		
		//Converting Java object to Json object
		JSONObject obj=(JSONObject)JavaObj;
		
		//read data using get()
		String BROWSER = obj.get("browser").toString();
		String URL = obj.get("url").toString();
		String UN=obj.get("un").toString();
		String PW=obj.get("pw").toString();
		String CAMPAIGNNAME=obj.get("campaignName").toString();
		String TARGETSIZE=obj.get("targetSize").toString();
		String CAMPNAME=obj.get("CampName").toString();
		
//		System.out.println(BROWSER);
//		System.out.println(URL);
//		System.out.println(UN);
//		System.out.println(PW);
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PW);	
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();	
		
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNNAME);
		driver.findElement(By.name("targetSize")).clear();
		driver.findElement(By.name("targetSize")).sendKeys(TARGETSIZE);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		
		if(msg.contains(CAMPNAME))
		{
			System.out.println("Campaign Verified and created");
		}
		else 
		{
			System.out.println("Campaign not verified");
		}
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).perform();
		WebElement logout = driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
		logout.click();
				
	}

}
