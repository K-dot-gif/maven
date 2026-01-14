package com.ncssoft;

import org.xl.ExcelsheetReader;

public class ConstantExcel {
	
	static ExcelsheetReader DataReader=new ExcelsheetReader("C:\\selenium automation 1\\MavenProject\\testdata\\karthikautomation.xlsx");
	
	
		public static  String browser = DataReader.getCellData(0, 1, 1);
		public static String url = DataReader.getCellData(0, 2, 1);
		
}
