package testNG;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateCampaign {
  
	@Test(dataProvider = "loginDetails")
  public void login(String un, String pw) 
	{
		Reporter.log(un +"===="+ pw);	
    }
	
	@DataProvider
	public Object[][] loginDetails()
	{
		Object[][] objArr = new Object[4][2];
		
		objArr[0][0] = "divya";
		objArr[0][1] = "d123";
		objArr[1][0] = "Shubha";
		objArr[1][1] = "s123";
		objArr[2][0] = "nancy";
		objArr[2][1] = "n123";
		objArr[3][0] = "shekhar";
		objArr[3][1] = "sk123";
		
		return objArr;
	}
}
