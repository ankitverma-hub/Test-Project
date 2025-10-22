package design;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "add-to-cart-sauce-labs-backpack")
	private WebElement addtocartbtn1;
	
	@FindBy(id = "add-to-cart-sauce-labs-bike-light")
	private WebElement addtocartbtn2;
	
	@FindBy(id="add-to-cart-sauce-labs-bolt-t-shirt")
	private WebElement addtocartbtn3;
	
	@FindBy(id="add-to-cart-sauce-labs-fleece-jacket")
	private WebElement addtocartbtn4;
	

	@FindBy(id = "shopping_cart_container")
	private WebElement cartimg;

	
	public WebElement getAddtocartbtn1() {
		return addtocartbtn1;
	}

	public WebElement getAddtocartbtn2() {
		return addtocartbtn2;
	}
	public WebElement getAddtocartbtn3() {
		return addtocartbtn3;
	}
	
	public WebElement getAddtocartbtn4() {
		return addtocartbtn4;
	}

	public WebElement getCartimg() {
		return cartimg;
	}

	
	//BusinessLogic
	public void homepage1(WebDriver driver) throws InterruptedException, EncryptedDocumentException, IOException {
	
		getAddtocartbtn1().click();
		Thread.sleep(1000);
		getAddtocartbtn2().click();
		Thread.sleep(1000);
		getCartimg().click();
		Thread.sleep(1000);
		CartValidation c = new CartValidation(driver);
		c.addToCartVerification();

	
	}
	
	public void homepage2(WebDriver driver) throws InterruptedException, EncryptedDocumentException, IOException {
		getAddtocartbtn3().click();
		Thread.sleep(1000);
		getAddtocartbtn4().click();
		Thread.sleep(1000);
		getCartimg().click();
		Thread.sleep(1000);
		CartValidation c = new CartValidation(driver);
		c.addToCartVerification();
	}
	
}











