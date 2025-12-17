package testNG;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class Screenshot {
  @Test
  public void f() throws IOException {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  driver.get("https://en-gb.facebook.com/");
	  
	  Date d1=new Date();
	  
	  String time=d1.toString().replace(" ", "-").replace(":", "-");
	  
	  TakesScreenshot ts=(TakesScreenshot) driver;
	  File temp = ts.getScreenshotAs(OutputType.FILE);
	  
	  File dest=new File("./errorshots/takess"+time+".png");
	  
	  FileHandler.copy(temp, dest);  	  
  }
}
