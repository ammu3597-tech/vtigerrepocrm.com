package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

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

public class TestCase6 {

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
	   Row row= sh.getRow(7);
	   String cel=row.getCell(2).toString()+randomNum;
	   String ContactName=row.getCell(3).getStringCellValue();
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
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		// verify header 
	
		WebElement headerEle = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		String header = headerEle.getText();
		if(header.contains(cel))
		{
			System.out.println(cel+"Header is created");
		}
		else {
			System.out.println(cel+"Header is  not created");
		}
		//navigate to contact module
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(ContactName);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
		Set<String> set=driver.getWindowHandles();
		Iterator<String> it=set.iterator();
		while(it.hasNext()){
		String windowId=it.next();
		driver.switchTo().window(windowId);
		
		String actualurl=driver.getCurrentUrl();
		if(actualurl.contains("Accounts&action")) {
			break;
		}
		}
		
		driver.findElement(By.name("search_text")).sendKeys(cel);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+cel+"']")).click();
		
		
		Set<String> set1=driver.getWindowHandles();
		Iterator<String> it1=set1.iterator();
		while(it1.hasNext()){
		String windowId=it1.next();
		driver.switchTo().window(windowId);
		
		String actualurl=driver.getCurrentUrl();
		if(actualurl.contains("Contacts&action")) {
			break;
		}
		}
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
	    WebElement ele=driver.findElement(By.xpath("//a[text()='Sign Out']"));
	    action.moveToElement(ele).perform();
	    ele.click();
	    driver.quit();
		 

	}

}
