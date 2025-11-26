package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read {

	public static void main(String[] args) throws Throwable, IOException  {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("F:\\ReadData.xlsx");

        Workbook wb=WorkbookFactory.create(fis);
        Sheet sh=wb.getSheet("org");
        Row row=sh.getRow(1);
        String cel=row.getCell(2).getStringCellValue();
        System.out.println(cel);

	}

}
