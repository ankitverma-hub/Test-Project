package testScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import design.Confirmationpage;
import design.HomePage;
import design.Summarypage;
import design.VarificationPage;
import fileUtility.BaseClass;
import fileUtility.ExcelFileUtility;


public class Script1 extends BaseClass {
	
	@Test
	public void customer1() throws EncryptedDocumentException, IOException, InterruptedException {
		VarificationPage v = new VarificationPage(driver);
		v.loginVarification();
		ExcelFileUtility e = new ExcelFileUtility();
		HomePage h = new HomePage(driver);
		h.homepage1(driver);
		String fn=e.readDataFromExcelSheet("sourcedata", 1, 7);
		String ln=e.readDataFromExcelSheet("sourcedata", 1, 8);
		int code=(int) e.readNumericDataFromExcelSheet("sourcedata", 1, 9);
		Summarypage sm = new Summarypage(driver);
		sm.summaryValidation(fn, ln, code);
		Confirmationpage c = new Confirmationpage(driver);
		c.confirmationmsg();
		
	}
	
}