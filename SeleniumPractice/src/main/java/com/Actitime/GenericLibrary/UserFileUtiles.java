package com.Actitime.GenericLibrary;

import java.io.IOException;

public class UserFileUtiles {
	public static void main(String[] args) throws IOException {
		FileUtils f=new FileUtils();
		String un = f.readData("username");
		String customerName = f.ReadFromExcelStringData("CustomerData", 1, 1);
		double sno = f.ReadFromExcelNumericData("customerData", 1, 0);
		System.out.println(un);
		System.out.println(customerName);
		System.out.println(sno);
		
	}


}
