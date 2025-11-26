package com.domainNmae.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell; 
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtillity {


	     public String getDataFromExcel(String sheetName, int rowNum, int cellNum) throws Exception {
	    		FileInputStream fis = new FileInputStream("./testdata/ReadData.xlsx");
	    		Workbook wb = WorkbookFactory.create(fis);

	    		Sheet sheet = wb.getSheet(sheetName);
	    		Row row = sheet.getRow(rowNum);       // ← ROW
	    		Cell cell = row.getCell(cellNum);     // ← CELL

	    		String value = cell.getStringCellValue();

	    		wb.close();
	    		return value;
	

	      
	}
	
	public int getRowCount(String sheetName) throws Throwable{
		FileInputStream fis= new FileInputStream("./testdata/ReadData.xlsx");
	       Workbook wb=WorkbookFactory.create(fis);
	       int rowCount=wb.getSheet(sheetName).getLastRowNum();
	       return rowCount;
	       
	}
	
	public void setdateBacktoExcel(String sheetName,int row,int cel,String data) throws Throwable{
	FileInputStream fis= new FileInputStream("./testdata/ReadData.xlsx");
    Workbook wb=WorkbookFactory.create(fis);
    wb.getSheet(sheetName).getRow(row).createCell(cel).setCellValue("fail");
    FileOutputStream fos= new FileOutputStream("./testdata/ReadData.xlsx"); 
    wb.write(fos);
    wb.close();
	}
}
