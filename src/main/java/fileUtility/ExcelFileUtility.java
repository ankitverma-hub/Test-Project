package fileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	/**
	 * This method is used to read String type of data from particular excel sheet
	 * @param sheetname
	 * @param row
	 * @param col
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	
	public String readDataFromExcelSheet(String sheetname,int row,int col) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/data/SourceData.xlsx");	
	Workbook w = WorkbookFactory.create(fis);
	String data = w.getSheet(sheetname).getRow(row).getCell(col).getStringCellValue();
	return data;

	}
	
	/**
	 * This method is used to read numerical type data from particular excel sheet
	 * @param sheetname
	 * @param row
	 * @param col
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public double readNumericDataFromExcelSheet(String sheetname,int row,int col) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/data/SourceData.xlsx");	
	Workbook w = WorkbookFactory.create(fis);
	int data =(int) w.getSheet(sheetname).getRow(row).getCell(col).getNumericCellValue();
	return data;

	}
}