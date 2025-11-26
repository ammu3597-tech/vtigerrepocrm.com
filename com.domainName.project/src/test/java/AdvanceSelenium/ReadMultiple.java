package AdvanceSelenium;

import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultiple {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("F:\\ReadData.xlsx");

        Workbook wb=WorkbookFactory.create(fis);
        Sheet sh=wb.getSheet("org");
       int rowCount=sh.getLastRowNum();
        for(int i=0;i<=rowCount;i++)
        {
        Row row=sh.getRow(i);
        String cel=row.getCell(0).toString();
        String cel2=row.getCell(1).toString();
        System.out.println(cel+" "+cel2);
        }
        wb.close();
        


	}

}
