package com.Actitime.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * @author Gayathri
 * This class is a Generic class which is having generic method used to read data from propertyfile
 * 
 */
public class FileUtils {
	/**
	 * This method is used Readdata from property file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String readData(String key) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/commondata.property");
		Properties p=new Properties();
		p.load(f);
		String data = p.getProperty(key);
		return data;
	}
	/**
	 * This method is used Readdata from Excel file with StringData
	 * @param s
	 * @param r
	 * @param c
	 * @return
	 * @throws IOException
	 */
	public String ReadFromExcelStringData(String s,int r,int c) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(f);
		String data = wb.getSheet(s).getRow(r).getCell(c).getStringCellValue();
		return data;	
	}
	/**
	 * This method is used Readdata from Excel file with NumericData
	 * @param s
	 * @param r
	 * @param c
	 * @return
	 * @throws IOException
	 */
	public double ReadFromExcelNumericData(String s,int r,int c) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/selenium.xlsx");
		Workbook wb = WorkbookFactory.create(f);
		double data = wb.getSheet(s).getRow(r).getCell(c).getNumericCellValue();
		return data;	
	}

}
