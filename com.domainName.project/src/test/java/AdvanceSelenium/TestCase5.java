package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Random;
import java.util.Calendar;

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

public class TestCase5 {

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
	    Sheet sh= wb.getSheet("Contact");
	   Row row= sh.getRow(1);
	   String lastName=row.getCell(2).toString()+randomNum;
	  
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
		
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		  
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		String startdate=sim.format(date);
		System.out.println(startdate);
		
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String endDate=sim.format(cal.getTime());
		
		
		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(startdate);
		
		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(endDate);
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		// verify header 
		
	   String str=driver.findElement(By.xpath("//span[@id='dtlview_Last Name']")).getText();
	   if(str.equals(lastName))
		{
			System.out.println(lastName+"information is created");
		}
		else {
			System.out.println(lastName+"information is  not created");
		}
	   
	   
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
	    WebElement ele=driver.findElement(By.xpath("//a[text()='Sign Out']"));
	    action.moveToElement(ele).perform();
	    ele.click();
	    driver.quit();

	}



	}
