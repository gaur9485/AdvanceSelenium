package genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.comcast.crm.objectRepository.LoginPage;

public class NinjaCRMLogin {
	
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		
		LoginPage lp=new LoginPage(driver);
		
		lp.getUsername().sendKeys("rmgyantra");
		lp.getPassword().sendKeys("rmgy@9999");
		
		lp.getLoginbtn().click();
	}

}
