package design;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import fileUtility.BaseClass;
import fileUtility.ExcelFileUtility;

public class CartValidation extends BaseClass {
		
	public CartValidation(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//div[@class='inventory_item_name']")
		private List<WebElement> item1;
		
		public List<WebElement> getItem1() {
			return item1;
		}
	
	/**
	 * This method is used to validate Items from cart
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
		public void addToCartVerification() throws EncryptedDocumentException, IOException {
		ExcelFileUtility e=new ExcelFileUtility();
		int count = item1.size();
		int addedproduct=(int) e.readNumericDataFromExcelSheet("sourcedata", 1, 5);
		Assert.assertEquals(count, addedproduct, "item not validated");
		Reporter.log("item-Validated",true);
		}
		
		public ArrayList<String> itemselected() {
			ArrayList<String> a1= new ArrayList<String>();
			for(WebElement w : item1) {
				a1.add(w.getText());
			}
			return a1;
		}
	}
