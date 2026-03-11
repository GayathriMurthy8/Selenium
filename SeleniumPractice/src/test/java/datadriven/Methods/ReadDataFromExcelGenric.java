package datadriven.Methods;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelGenric {
public void readdata(String sheet,int r,int cell) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	int row = wb.getSheet(sheet).getLastRowNum();
	for(int i=0;i<row;i++) {
		String data = wb.getSheet(sheet).getRow(r).getCell(cell).getStringCellValue();
		System.out.println(data);
	}
}
}
