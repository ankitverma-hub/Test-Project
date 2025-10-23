package design;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import fileUtility.BaseClass;

public class Checkoutpage extends BaseClass {
	
	public Checkoutpage(WebDriver driver){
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
	public void checkout(String fn,String ln,int code) throws EncryptedDocumentException, IOException, InterruptedException {
		getCheckoutbtn().click();
		Thread.sleep(1000);
		getFntextfield().sendKeys(fn);
		Thread.sleep(1000);
		getLntextfield().sendKeys(ln);
		Thread.sleep(1000);
		getCodetextfield().sendKeys(String.valueOf(code));
		getContinuebtn().click();
		SummaryValidation sm = new SummaryValidation(driver);
		sm.itemsummarypage();
	}
}
