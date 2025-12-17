//package ddt;
//
//public class CreateProductUsingExcelData {
//	public static void main(String[] args) {
//		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo-
//				QSP\\OneDrive\\Desktop\\comm.properties");
//				Properties prop = new Properties();
//				prop.load(fis);
//				String BROWSER = prop.getProperty("browser");
//				String URL = prop.getProperty("url");
//				String UN = prop.getProperty("un");
//				String PW = prop.getProperty("pw");
//				WebDriver driver = null;
//				if (BROWSER.equals("edge")) {
//				driver = new EdgeDriver();
//				} else if (BROWSER.equals("chrome")) {
//				driver = new ChromeDriver();
//				} else {
//				driver = new FirefoxDriver();
//				}
//				Random ran = new Random();
//				int rancount = ran.nextInt(1000);
//				// Reading The data from Excel File
//				FileInputStream fis2 = new FileInputStream("C:\\Users\\Lenovo-
//				QSP\\OneDrive\\Desktop\\Campaign.xlsx");
//				Workbook wb = WorkbookFactory.create(fis2);
//				String ProductName =
//				wb.getSheet("Product").getRow(1).getCell(0).getStringCellValue()+rancount;
//				String DROPDOWN1 =
//				wb.getSheet("Product").getRow(1).getCell(1).getStringCellValue();
//				String Quantity = wb.getSheet("Product").getRow(1).getCell(2).getStringCellValue();
//				String Price = wb.getSheet("Product").getRow(1).getCell(3).getStringCellValue();
//				String DROPDOWN2 =
//				wb.getSheet("Product").getRow(1).getCell(4).getStringCellValue();
//				//Login To Application Using Properties
//				driver.manage().window().maximize();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//				driver.get(URL);
//				driver.findElement(By.id("username")).sendKeys(UN);
//				driver.findElement(By.id("inputPassword")).sendKeys(PW);
//				driver.findElement(By.xpath("//button[text()='Sign In']")).click();
//				Thread.sleep(2000);
//				//Create Product Using Excel
//				driver.findElement(By.linkText("Products")).click();
//				driver.findElement(By.xpath("//span[text()='Add Product']")).click();
//				driver.findElement(By.name("productName")).sendKeys(ProductName);
//				WebElement dropdown1 = driver.findElement(By.name("productCategory"));
//				Select sel = new Select(dropdown1);
//				sel.selectByValue(DROPDOWN1);
//				WebElement quant = driver.findElement(By.name("quantity"));
//				quant.clear();
//				quant.sendKeys(Quantity);
//				WebElement price = driver.findElement(By.name("price"));
//				price.clear();
//				price.sendKeys(Price);
//				WebElement dropdown2 = driver.findElement(By.name("vendorId"));
//				Select sel2 = new Select(dropdown2);
//				dropdown2.click();
//				sel2.selectByVisibleText(DROPDOWN2);
//				driver.findElement(By.xpath("//button[text()='Add']")).click();
//				WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
//				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//				wait.until(ExpectedConditions.visibilityOf(toastmsg));
//				String msg = toastmsg.getText();
//				if (msg.contains(ProductName)) {
//				System.out.println("Product Verified and created");
//				} else {
//				System.out.println("Product not verified");
//				}
//				Thread.sleep(1000);
//				driver.findElement(By.xpath("//button[@aria-label='close']")).click();
//				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
//				Actions act = new Actions(driver);
//				act.moveToElement(icon).perform();
//				WebElement logout =
//				driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
//				logout.click();
//				}
//				}
//	
//
//
