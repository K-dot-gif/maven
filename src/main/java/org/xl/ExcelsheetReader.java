package org.xl;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelsheetReader {
	
	XSSFWorkbook wb;
	XSSFSheet sheet1;
	public ExcelsheetReader(String excelpath)
	{
      try {
		File src = new File(excelpath);   //file type Hssf Wrk book (if else)
			
			FileInputStream check = new FileInputStream(src);
			
			 wb = new  XSSFWorkbook(check);
			
			 //sheet1 = wb.getSheetAt(0);
	}  catch (Exception e) {
		
		System.out.println(e.getMessage());
	}
	}
	
	public String getdata(int sheetnumber,int row,int column){
		
		sheet1 = wb.getSheetAt(sheetnumber);
		System.out.println( row+"ntnggggg"+ column);
		String data = String.valueOf(sheet1.getRow(row).getCell(column).getStringCellValue());
      return data;
		
		
	}
	
	public int getRowCount(int sheetindex)
 	{
		int row=wb.getSheetAt(sheetindex).getLastRowNum();
	   
		row=row+1;
		
		return row;
	}
	
	public  String getCellData(int sheet,int rowno,int colno)
	{
		sheet1 = wb.getSheetAt(sheet);
		String cellValue = null;
		CellType cellType = getCellType(sheet1,rowno,colno);
	
		switch (cellType)
		{
		case NUMERIC: 
			DataFormatter fmt = new DataFormatter();
			cellValue = fmt.formatCellValue(sheet1.getRow(rowno).getCell(colno));
			//cellValue = ""+sheet1.getRow(rowno).getCell(colno).getNumericCellValue();
			break;
		case STRING:
			cellValue = sheet1.getRow(rowno).getCell(colno).getStringCellValue();
			break;
		case BOOLEAN:
			cellValue = ""+sheet1.getRow(rowno).getCell(colno).getBooleanCellValue();
			break;
			
			default :
				
			
		}
		
		return cellValue;
	}
	
	public  CellType getCellType(XSSFSheet sht, int rowno, int colno)
	{
		XSSFCell cell = sht.getRow(rowno).getCell(colno);
		CellType ctype = cell.getCellType();
		return ctype;
	}

}
