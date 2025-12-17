package ninjaCRM.practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FetchDataFromExcelToLogin {
	public static void main(String[] args) throws IOException {
		
FileInputStream fis = new FileInputStream("./src/test/resources/data/testData.xlsx");
		
        Workbook wb = WorkbookFactory.create(fis);       			
		String username = wb.getSheet("Sheet1").getRow(1).getCell(0).toString();		
		String pass = wb.getSheet("Sheet1").getRow(1).getCell(1).toString();
		
		WebDriver driver = new EdgeDriver();	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://49.249.28.218:8098/");

		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("inputPassword")).sendKeys(pass);
		
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	}

}
