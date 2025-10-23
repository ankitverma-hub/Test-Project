package design;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import fileUtility.BaseClass;

public class SummaryValidation extends BaseClass {
	
	public SummaryValidation(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[@class='inventory_item_name']")
	private List<WebElement> items;

	
	public List<WebElement> getItems() {
		return items;
	}
	
	public void itemsummarypage() {
		CartValidation c = new CartValidation(driver);
		ArrayList<String> a2= new ArrayList<String>();
		for(WebElement w : items) {
			a2.add(w.getText());
		}
		Assert.assertEquals(c.itemselected(), a2,"Order-Summary Varification Failed");
		Reporter.log("Order-Summary Varification Succeseful",true);
	}
	
}
