package fileUtility;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import design.LoginPage;

public class BaseClass {
	
	public WebDriver driver;
	
	ExcelFileUtility f=new ExcelFileUtility();
	
	@BeforeSuite
	
	public void dBconnection() {
		Reporter.log("Database is connected",true);
	}
	@BeforeTest
	
	public void launchingBrowser() throws EncryptedDocumentException, IOException {
		driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15000));
		driver.manage().window().maximize();
		String URL = f.readDataFromExcelSheet("sourcedata", 1, 1);
		driver.get(URL);
		Reporter.log("Browser-launched",true);
	}
	
	@BeforeMethod
	
	public void login() throws EncryptedDocumentException, IOException, InterruptedException {
		String un=f.readDataFromExcelSheet("sourcedata", 1, 2);
		String pw=f.readDataFromExcelSheet("sourcedata", 1, 3);
		LoginPage l = new LoginPage(driver);
		l.login(driver, un, pw);
	}
	
	@AfterMethod
	
	public void logout() {
		driver.findElement(By.xpath("//button[.='Open Menu']")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		Reporter.log("Logout-successfull",true);
	}
	
	@AfterTest
	
	public void closeBrowser() {
		driver.quit();
		Reporter.log("Browser-closed",true);
	}
	
	@AfterSuite
	
	public void dbDisconnect() {
		Reporter.log("Database-Disconnected",true);
	}
}	








