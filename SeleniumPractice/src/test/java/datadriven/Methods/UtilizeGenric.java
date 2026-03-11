package datadriven.Methods;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class UtilizeGenric {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		ReadDataFromExcelGenric r=new ReadDataFromExcelGenric();
		r.readdata("CustomerData", 0, 0);
		
	}
}
