package design;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import fileUtility.BaseClass;
import fileUtility.ExcelFileUtility;

public class Summarypage extends BaseClass {
	
	public Summarypage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "checkout")
	private WebElement checkoutbtn;
	
	@FindBy(id = "first-name")
	private WebElement fntextfield;
	
	@FindBy(id = "last-name")
	private WebElement lntextfield;
	
	@FindBy(id = "postal-code")
	private WebElement codetextfield;
	
	@FindBy(id = "continue")
	private WebElement continuebtn;

	
	public WebElement getCheckoutbtn() {
		return checkoutbtn;
	}
	
	public WebElement getFntextfield() {
		return fntextfield;
	}

	public WebElement getLntextfield() {
		return lntextfield;
	}

	public WebElement getCodetextfield() {
		return codetextfield;
	}
	
	public WebElement getContinuebtn() {
		return continuebtn;
	}
	
	//Business logic
	/**
	 * This method is designed for Summary-Verification
	 * @param fn
	 * @param ln
	 * @param code
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void summaryValidation(String fn,String ln,int code) throws EncryptedDocumentException, IOException, InterruptedException {
		ExcelFileUtility e = new ExcelFileUtility();
		getCheckoutbtn().click();
		Thread.sleep(1000);
		getFntextfield().sendKeys(fn);
		Thread.sleep(1000);
		getLntextfield().sendKeys(ln);
		Thread.sleep(1000);
		getCodetextfield().sendKeys(String.valueOf(code));
		getContinuebtn().click();
		int itoms = (int)e.readNumericDataFromExcelSheet("sourcedata", 1, 5);
		List<WebElement> numberOfaddedItom = driver.findElements(By.xpath("//div[@class='inventory_item_name']"));
		int count=numberOfaddedItom.size();
		if(count==itoms) {
			Reporter.log("Summary,Validation-successful",true);
		}
		else {
			Reporter.log("Summary,Validation-failed",true);
		}
		Thread.sleep(1000);
	}
}
