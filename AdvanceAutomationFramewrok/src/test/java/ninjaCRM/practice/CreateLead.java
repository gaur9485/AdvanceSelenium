package ninjaCRM.practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CreateLead {
	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		String parentWindowId = driver.getWindowHandle();
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");	
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		driver.findElement(By.linkText("Leads")).click();
		driver.findElement(By.xpath("//span[text()='Create Lead']")).click();
		
		driver.findElement(By.name("name")).sendKeys("Kumar");
		
		driver.findElement(By.name("company")).sendKeys("abc");
		
		driver.findElement(By.name("leadSource")).sendKeys("pqr");
		driver.findElement(By.name("industry")).sendKeys("root");
		driver.findElement(By.name("phone")).sendKeys("5467893451");
		driver.findElement(By.name("leadStatus")).sendKeys("Active");
		driver.findElement(By.xpath("//label[text()='Campaign']/..//*[name()='svg']")).click();
		
Set<String> allWindowIds = driver.getWindowHandles();
		
		allWindowIds.remove(parentWindowId);
		
		for(String wi:allWindowIds)
		{
			driver.switchTo().window(wi);
			//driver.findElement(By.id("search-input")).sendKeys("CAM00557");
		}	
		driver.findElement(By.id("search-input")).sendKeys("CAM00557");
		driver.findElement(By.xpath("//button[@class='select-btn']")).click();
		
		driver.switchTo().window(parentWindowId);
		driver.findElement(By.xpath("//button[text()='Create Lead']")).click();
		
		
	}

}
