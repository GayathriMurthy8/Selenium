package datadriven.Methods;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadAllDataFromExcel {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	row();
	cell();
}
public static void row() throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	int row = wb.getSheet("CustomerData").getLastRowNum();
	for(int i=0;i<row;i++) {
		String data = wb.getSheet("CustomerData").getRow(i+1).getCell(1).getStringCellValue();
		System.out.println(data);
	}
}
public static void cell() throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	short cell = wb.getSheet("CustomerData").getRow(1).getLastCellNum();
	for(int i=0;i<cell-1 ;i++) {
		String data = wb.getSheet("CustomerData").getRow(1).getCell(i+1).getStringCellValue();
		System.out.print(data+" ");
	}
}
}
