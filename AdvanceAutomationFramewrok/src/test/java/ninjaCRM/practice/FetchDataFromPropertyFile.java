package ninjaCRM.practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FetchDataFromPropertyFile {
	public static void main(String[] args) throws IOException {
		
FileInputStream fis = new FileInputStream("./src/test/resources/data/commonData.properties");
		
		Properties prop = new Properties();
		prop.load(fis);
		
		String url = prop.getProperty("url");		
		String username = prop.getProperty("username");		
		String pass = prop.getProperty("pass");
		String Browser = prop.getProperty("browser");
		
		System.out.println(Browser);
		
		WebDriver driver = new EdgeDriver();	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(url);

		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(pass);
		
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	}

}
