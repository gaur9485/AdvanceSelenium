package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.comcast.genericUtilities.WebDriverUtility;

public class HomePage extends WebDriverUtility {
	
	WebDriver driver;
	
	
	//initialization
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		
		PageFactory.initElements(driver,this);
	}
	
	//declaration
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement createCampaignbtn;
	
	@FindBy(linkText = "Campaigns")
	private WebElement campaignLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactLink;
	
	@FindBy(linkText = "Leads")
	private WebElement leadsLink;
	
	@FindBy(linkText = "Opprotunities")
	private WebElement opportunitiesLink;
	
	@FindBy(linkText = "Products")
	private WebElement productsLink;
	
	@FindBy(linkText = "Quotes")
	private WebElement quotesLink;
	
	@FindBy(linkText = "Purchase Order")
	private WebElement purchaseOrderLink;
	
	@FindBy(linkText = "Sales Order")
	private WebElement salesOrderLink;
	
	@FindBy(linkText = "Invoice")
	private WebElement invoiceLink;
	
	@FindBy(xpath = "//li[text()=\"Admin Console\"]") 
	private WebElement AdminConsole; 
	
	@FindBy(xpath = "//*[name()='svg' and @data-icon='user']") 
	private WebElement usericonlogo; 
	
	@FindBy(xpath = "//div[text()='Logout ']") 
	private WebElement logoutbtn; 
	
	@FindBy(xpath = "//div[text()='Create User']") 
	private WebElement createuser; 
	
	@FindBy(xpath = "//div[text()='View Users']") 
	private WebElement viewuser;
	
	@FindBy(xpath = "//div[@role='alert']") 
	private WebElement verifyToastMsg; 
	
	@FindBy(xpath = "//button[@aria-label='close']") 
	private WebElement closeMessageBtn;
	
	
	
	
    // generating getters
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreateCampaignbtn() {
		return createCampaignbtn;
	}

	public WebElement getCampaignLink() {
		return campaignLink;
	}

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getLeadsLink() {
		return leadsLink;
	}

	public WebElement getOpportunitiesLink() {
		return opportunitiesLink;
	}

	public WebElement getProductsLink() {
		return productsLink;
	}

	public WebElement getQuotesLink() {
		return quotesLink;
	}

	public WebElement getPurchaseOrderLink() {
		return purchaseOrderLink;
	}

	public WebElement getSalesOrderLink() {
		return salesOrderLink;
	}

	public WebElement getInvoiceLink() {
		return invoiceLink;
	}

	public WebElement getAdminConsole() {
		return AdminConsole;
	}

	public WebElement getUsericonlogo() {
		return usericonlogo;
	}

	public WebElement getLogoutbtn() {
		return logoutbtn;
	}

	public WebElement getCreateuser() {
		return createuser;
	}

	public WebElement getViewuser() {
		return viewuser;
	}

	public WebElement getVerifyToastMsg() {
		return verifyToastMsg;
	}

	public WebElement getCloseMessageBtn() {
		return closeMessageBtn;
	}

	
	//Business Logic
	
	public void viewUser(WebDriver driver) throws Throwable 
	{ 
		Thread.sleep(1000); 
		mouseHoverOnWebelemment(driver, AdminConsole); 
		viewuser.click(); 
		} 
	
	  /** * * @param driver * @throws Throwable */
	public void logOut(WebDriver driver) throws Throwable
	{ 
		mouseHoverOnWebelemment(driver, getUsericonlogo()); 
		Thread.sleep(1000);
	
	logoutbtn.click(); 
	}

/** * This method is used to Verify the toast msg * * @param driver * @return */ 
public String verifyMsgCampaign(WebDriver driver, String textMsg) throws Throwable 
{ 
	WebDriverUtility wlib = new WebDriverUtility(); 
	wlib.waitForVisibilityOfElement(driver,verifyToastMsg); 
	String msg = verifyToastMsg.getText(); 
	System.out.println(msg); 
	Assert.assertEquals("Campaign "+textMsg+" Successfully Added", msg); 
	Thread.sleep(1000);
	closeMessageBtn.click(); 
	Thread.sleep(1000); 
	return msg;	
}

public String verifyMsgContact(WebDriver driver, String textMsg) throws Throwable 
{ 
	WebDriverUtility wlib = new WebDriverUtility(); 
	wlib.waitForVisibilityOfElement(driver,verifyToastMsg); 
	String msg = verifyToastMsg.getText(); 
	System.out.println(msg);
	Assert.assertEquals("Contact "+textMsg+" Successfully Added", msg);
	//Thread.sleep(1000);
	closeMessageBtn.click(); 
	Thread.sleep(1000); 
	return msg;	
}

public String verifyMsgProduct(WebDriver driver, String textMsg) throws Throwable 
{ 
	WebDriverUtility wlib = new WebDriverUtility(); 
	wlib.waitForVisibilityOfElement(driver,verifyToastMsg); 
	String msg = verifyToastMsg.getText(); 
	System.out.println(msg);
	Assert.assertEquals("Product "+textMsg+" Successfully Added", msg);
	Thread.sleep(1000);
	closeMessageBtn.click(); 
	Thread.sleep(1000); 
	return msg;	
}
}
