package datadriven.Methods;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel {
	public String ReadFromExcel(String s,int r,int c) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(f);
		String data = wb.getSheet(s).getRow(r).getCell(c).getStringCellValue();
		return data;
				
		
		
		
	}
}
