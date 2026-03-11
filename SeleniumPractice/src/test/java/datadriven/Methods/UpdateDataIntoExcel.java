package datadriven.Methods;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class UpdateDataIntoExcel {
public void updateDataMultiple(String sheet,int row,int cell,String data) throws EncryptedDocumentException, IOException {
	FileInputStream f=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
	Workbook wb = WorkbookFactory.create(f);
	wb.getSheet(sheet).getRow(row).getCell(cell).setCellValue(data);
	FileOutputStream fos=new FileOutputStream("./src/test/resources/testdata/selenium.xlsx");
	wb.write(fos);
	wb.close();
}
}
