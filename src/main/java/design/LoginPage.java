package design;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="user-name")
	private WebElement username;
	
	@FindBy(id="password")
	private WebElement password;
	
	@FindBy(id="login-button")
	private WebElement loginBtn;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	//Business logic
	
	/**
	 * This method is used to log in with valid credentials
	 * @param driver
	 * @param un
	 * @param pw
	 */
	public void login(WebDriver driver,String un,String pw) {
		getUsername().sendKeys(un);
		getPassword().sendKeys(pw);
		getLoginBtn().click();
	}
}













