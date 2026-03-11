package datadriven.Methods;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MethodsExcel {
	public void ReadFromExcel() throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(f);
		Sheet sheet = wb.getSheet("CustomerData");
		Row row = sheet.getRow(1);
		Cell cell = row.getCell(1);
		String data = cell.getStringCellValue();
		System.out.println(data);
		
	}
	public static void main(String[] args) throws IOException {
		MethodsExcel p=new MethodsExcel();
		p.ReadFromExcel();
	}

}
