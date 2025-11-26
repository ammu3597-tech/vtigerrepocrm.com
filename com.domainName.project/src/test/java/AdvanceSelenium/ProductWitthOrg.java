package AdvanceSelenium;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.domainName.javautility.JavaUtility;
import com.domainNmae.generic.fileutility.ExcelUtillity;
import com.domainNmae.generic.fileutility.JsonUtility;

public class ProductWitthOrg {

	public static void main(String[] args) throws FileNotFoundException, ParseException, Throwable {
		JsonUtility js=new JsonUtility();
       String Browser= js.getDataFromJsonUtility("browser");
       String URL= js.getDataFromJsonUtility("url");
       String USN= js.getDataFromJsonUtility("username");
       String PSW= js.getDataFromJsonUtility("password");
       
     JavaUtility jv=new JavaUtility();
     int randomnum=jv.randomnum();
     ExcelUtillity ex=new ExcelUtillity();
     
     String product=ex.getDataFromExcel("org", 1, 2);
     String quotes=ex.getDataFromExcel("org", 1, 3)+randomnum;
     String org=ex.getDataFromExcel("org", 1, 1)+randomnum;
     
     
       
       WebDriver driver=null;
		
		if(Browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		driver.get(URL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		


		driver.findElement(By.name("user_name")).sendKeys(USN);
		driver.findElement(By.name("user_password")).sendKeys(PSW);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		
		
		driver.findElement(By.xpath("//a[@href='index.php?module=Products&action=index']")).click();
		driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
		driver.findElement(By.name("productname")).sendKeys(product);
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(org);
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		
		Actions action =new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//td[@class='tabUnSelected']/a[text()='More']"))).perform();
		WebElement que=driver.findElement(By.xpath("//a[@name='Quotes']"));
		action.moveToElement(que).click().perform();
	   
		
		driver.findElement(By.xpath("//img[@alt='Create Quote...']")).click();
		driver.findElement(By.name("subject")).sendKeys(quotes);
		driver.findElement(By.xpath("//input[@name='account_name']")).click();
		
		
		Set<String> set0=driver.getWindowHandles();
		Iterator<String> it0=set0.iterator();
		while(it0.hasNext()){
		String windowId=it0.next();
		driver.switchTo().window(windowId);
		
		String actualurl=driver.getCurrentUrl();
		if(actualurl.contains("Quotes&action")) {
			break;
		}
		}
		
		driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys("basavannagudi");
		driver.findElement(By.xpath("//textarea[@name='bill_street']")).sendKeys("banglore");
		driver.findElement(By.xpath("//img[@id='searchIcon1']")).click();
		
		Set<String> set1=driver.getWindowHandles();
		Iterator<String> it1=set1.iterator();
		while(it1.hasNext()){
		String windowId=it1.next();
		driver.switchTo().window(windowId);
		
		String actualurl=driver.getCurrentUrl();
		if(actualurl.contains("Products&action")) {
			break;
		}
		}
		
		driver.findElement(By.name("search_text")).sendKeys(product);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+product+"']")).click();
		
		
		Set<String> set2=driver.getWindowHandles();
		Iterator<String> it2=set2.iterator();
		while(it1.hasNext()){
		String windowId=it2.next();
		driver.switchTo().window(windowId);
		
		String actualurl=driver.getCurrentUrl();
		if(actualurl.contains("Quotes&action")) {
			break;
		}
		}
	     driver.findElement(By.name("qty1")).sendKeys("1");
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
	driver.quit();
       
	}

}
