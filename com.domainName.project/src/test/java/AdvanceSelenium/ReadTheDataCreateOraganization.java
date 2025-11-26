package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

import javax.swing.text.DefaultEditorKit.DefaultKeyTypedAction;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ReadTheDataCreateOraganization {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("F:\\Selenium\\data.Properties");
		Properties pObj=new Properties();
		pObj.load(fis);
		
		String Browser=pObj.getProperty("browser");
		String URL=pObj.getProperty("url");
		String un=pObj.getProperty("username");
		String ps=pObj.getProperty("password");
		 
		Random random=new Random();
		int randomNum=random.nextInt(1000);
		
		FileInputStream fis1 = new FileInputStream("F:\\Selenium\\ReadData.xlsx");

	     
	     Workbook wb=WorkbookFactory.create(fis1);
	    Sheet sh= wb.getSheet("org");
	   Row row= sh.getRow(1);
	   String cel=row.getCell(1).toString()+randomNum;
	   wb.close();
		WebDriver driver=null;
		
		if(Browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(un);
		driver.findElement(By.name("user_password")).sendKeys(ps);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name=\"accountname\"]")).sendKeys(cel);
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		 
		
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
	    WebElement ele=driver.findElement(By.xpath("//a[text()='Sign Out']"));
	    action.moveToElement(ele).perform();
	    ele.click();
		
		driver.quit();
		
		
	}

}
