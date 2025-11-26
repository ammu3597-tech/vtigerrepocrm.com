package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class TestCase2 {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		JSONParser parser=new JSONParser();
		Object obj = parser.parse(new FileReader("F:\\Selenium\\dataApp.json"));


		JSONObject a=(JSONObject)obj;
		String Browser=a.get("browser").toString();
		String URL=a.get("url").toString();
		String un=a.get("username").toString();
		String ps=a.get("password").toString();
		Random random=new Random();
		int randomNum=random.nextInt(1000);
		 
		FileInputStream fis1 = new FileInputStream("F:\\Selenium\\ReadData.xlsx");
		

	     
	     Workbook wb=WorkbookFactory.create(fis1);
	    Sheet sh= wb.getSheet("org");
	   Row row= sh.getRow(4);
	   String cel=row.getCell(1).toString()+randomNum;
	   String industry =row.getCell(3).toString();
	   String type=row.getCell(4).toString();
	   wb.close();
		WebDriver driver=null;
		
		if(Browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		driver.get(URL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.name("user_name")).sendKeys(un);
		driver.findElement(By.name("user_password")).sendKeys(ps);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(cel);
		WebElement sel=driver.findElement(By.name("industry"));
		Select sele=new Select(sel);
		sele.selectByContainsVisibleText(industry);
		WebElement element=driver.findElement(By.name("accounttype"));
		Select select=new Select(element);
		select.selectByContainsVisibleText(type);
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		// verify header 
		
	   String str=driver.findElement(By.xpath("//span[@id='dtlview_Industry']")).getText();
	   if(str.equals(industry))
		{
			System.out.println(industry+"Header is created");
		}
		else {
			System.out.println(industry+"Header is  not created");
		}
	   
	   String stre=driver.findElement(By.xpath("//span[@id='dtlview_Type']")).getText();
	   if(stre.equals(type))
		{
			System.out.println(type+"Header is created");
		}
		else {
			System.out.println(type+"Header is  not created");
		}
	   
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
	    WebElement ele=driver.findElement(By.xpath("//a[text()='Sign Out']"));
	    action.moveToElement(ele).perform();
	    ele.click();
	    driver.quit();
	}

}
