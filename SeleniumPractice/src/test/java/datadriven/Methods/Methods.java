package datadriven.Methods;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Methods {
	public String readData(String key) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/commondata.property");
		Properties p=new Properties();
		p.load(f);
		String data = p.getProperty(key);
		return data;
	}
	public String ReadFromExcelStringData(String s,int r,int c) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(f);
		String data = wb.getSheet(s).getRow(r).getCell(c).getStringCellValue();
		return data;	
	}
	public double ReadFromExcelNumericData(String s,int r,int c) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(f);
		double data = wb.getSheet(s).getRow(r).getCell(c).getNumericCellValue();
		return data;	
	}
}
