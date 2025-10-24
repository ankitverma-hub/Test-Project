package design;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;

import fileUtility.BaseClass;
import fileUtility.ExcelFileUtility;

public class LoginVarificationPage extends BaseClass {
	
	public LoginVarificationPage(WebDriver driver){
		this.driver=driver;
	}
	
	/**
	 * This method is designed for log in verification
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public void loginVarification() throws EncryptedDocumentException, IOException {
		ExcelFileUtility e = new ExcelFileUtility();
		List<WebElement> allproduct = driver.findElements(By.xpath("//div[@data-test='inventory-item-name']"));
		int count=allproduct.size();
		int product = (int)e.readNumericDataFromExcelSheet("sourcedata", 1, 4);
		Assert.assertEquals(count, product,"Login-Failed");
		Reporter.log("Login-succesfull",true);
	}
}
