package design;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import fileUtility.BaseClass;
import fileUtility.ExcelFileUtility;

public class CartValidation extends BaseClass {
		
	public CartValidation(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//div[@class='inventory_item_name']")
		WebElement item1;
		
		public WebElement getItem1() {
			return item1;
		}
	
	/**
	 * This method is used to validate Items from cart
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
		public void addToCartVerification() throws EncryptedDocumentException, IOException {
		ExcelFileUtility e=new ExcelFileUtility();
		for(int i=0;i<=5;i++) {
			String p1=item1.getText();
			String data = e.readDataFromExcelSheet("sourcedata", i+1, 6);
			if(p1.equals(data)) {
				Reporter.log("item-Validated",true);
			}
		}
	}
}
