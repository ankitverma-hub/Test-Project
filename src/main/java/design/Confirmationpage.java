package design;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

/**
 * This method is designed for verify order Confirmation
 */
public class Confirmationpage {
	
	public Confirmationpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="finish")
	private WebElement finishbtn;
	
	public WebElement getFinishbtn() {
		return finishbtn;
	}
	@FindBy(xpath = "//h2[@class='complete-header']")
	private WebElement confirmationMsg;

	public WebElement getConfirmationMsg() {
		return confirmationMsg;
	}
	public void confirmationmsg() {
		getFinishbtn().click();
		String msg = getConfirmationMsg().getText();
		Reporter.log(msg,true);
	}
}
