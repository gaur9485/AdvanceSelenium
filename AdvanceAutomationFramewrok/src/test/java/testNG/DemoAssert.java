package testNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoAssert {
  @Test
  public void f() {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  driver.get("https://demowebshop.tricentis.com/");
	  
	  String expectedTitle= "Demo Web Shops";
	  String actualTitle= "Demo Web Shop";
	  
	  SoftAssert sa=new SoftAssert();
	  sa.assertEquals(actualTitle, expectedTitle);
	  
	  System.out.println("Navigated successfully");
	  
	  sa.assertAll();
  }
}
