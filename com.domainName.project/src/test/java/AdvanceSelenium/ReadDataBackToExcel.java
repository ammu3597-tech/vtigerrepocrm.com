package AdvanceSelenium;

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

public class ReadDataBackToExcel {

	public static void main(String[] args) throws Throwable, Exception {
		// TODO Auto-generated method stub
     FileInputStream fis= new FileInputStream("F:\\ReadData.xlsx");
     
     Workbook wb=WorkbookFactory.create(fis);
    Sheet sh= wb.getSheet("org");
   Row row= sh.getRow(1);
     Cell cel=row.createCell(3);
     cel.setCellType(CellType.STRING);
     cel.setCellValue("yes");
     FileOutputStream fos= new FileOutputStream("F:\\ReadData.xlsx"); 
     wb.write(fos);
     wb.close();
     System.out.println("executed");
     
     

	
		
	}

}
