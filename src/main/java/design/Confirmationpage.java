package design;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import com.google.common.io.Files;

import fileUtility.BaseClass;

/**
 * This method is designed for verify order Confirmation
 */
public class Confirmationpage extends BaseClass {
	
	public Confirmationpage(WebDriver driver) {
		this.driver=driver;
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
	public void screenshot() throws IOException {
		TakesScreenshot t=(TakesScreenshot)driver;
		File source = t.getScreenshotAs(OutputType.FILE);
		File destination = new File("./Screenshot/screenshot.png");
		Files.copy(source, destination);
	}
	
	public void confirmationmsg() throws InterruptedException, IOException {
		getFinishbtn().click();
		String msg = getConfirmationMsg().getText();
		Reporter.log(msg,true);
		Thread.sleep(2000);
		screenshot();
	}
}
