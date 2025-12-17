package ninjaCRM.practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CreateContact {
	
	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		String parentWindowId = driver.getWindowHandle();
		
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");	
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		
		driver.findElement(By.name("organizationName")).sendKeys("Sky");
		driver.findElement(By.name("title")).sendKeys("Contact1");
		driver.findElement(By.name("contactName")).sendKeys("ABC");
		driver.findElement(By.name("mobile")).sendKeys("2345678196");
		driver.findElement(By.xpath("//label[text()='Campaign']/..//*[name()='svg']")).click();
		Set<String> allWindowIds = driver.getWindowHandles();
		
		allWindowIds.remove(parentWindowId);
		
		for(String wi:allWindowIds)
		{
			driver.switchTo().window(wi);
		}	
		driver.findElement(By.id("search-input")).sendKeys("CAM00557");
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		
		driver.switchTo().window(parentWindowId);
		driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
	}

}
