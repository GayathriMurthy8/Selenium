package datadriven.Methods;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class UpdateExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet("CustomerData").getRow(1).getCell(1).setCellValue("Honey");
		FileOutputStream fos=new FileOutputStream("./src/test/resources/testdata/selenium.xlsx");
		wb.write(fos);
		wb.close();
	}

}
