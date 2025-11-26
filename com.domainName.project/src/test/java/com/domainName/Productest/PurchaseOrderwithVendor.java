package com.domainName.Productest;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.domainName.javautility.JavaUtility;
import com.domainNmae.generic.fileutility.ExcelUtillity;
import com.domainNmae.generic.fileutility.JsonUtility;

public class PurchaseOrderwithVendor {

	public static void main(String[] args) throws FileNotFoundException, ParseException, Throwable {
		// TODO Auto-generated method stub
		JsonUtility js=new JsonUtility();
	       String Browser= js.getDataFromJsonUtility("browser");
	       String URL= js.getDataFromJsonUtility("url");
	       String USN= js.getDataFromJsonUtility("username");
	       String PSW= js.getDataFromJsonUtility("password");
	       
	     JavaUtility jv=new JavaUtility();
	     int randomnum=jv.randomnum();
	     ExcelUtillity ex=new ExcelUtillity();
	     
	     String vendorname=ex.getDataFromExcel("org", 1, 8)+randomnum;
	     String product=ex.getDataFromExcel("org", 1, 4)+randomnum;
	     String purchage=ex.getDataFromExcel("org", 1, 4)+randomnum;
	     
	    
	     
	       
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
			
			Actions action=new Actions(driver);
			action.moveToElement(driver.findElement(By.xpath("//a[text()='More']"))).perform();
			action.moveToElement(driver.findElement(By.xpath("//a[@name='Vendors']"))).click().perform();
			driver.findElement(By.xpath("//img[@alt='Create Vendor...']")).click();
			driver.findElement(By.xpath("//input[@name='vendorname']")).sendKeys(vendorname);
			driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
			
			driver.findElement(By.xpath("//a[@href='index.php?module=Products&action=index']")).click();
			driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
			driver.findElement(By.name("productname")).sendKeys(product);
			driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
			
			
			action.moveToElement(driver.findElement(By.xpath("//a[text()='More']"))).perform();
			action.moveToElement(driver.findElement(By.xpath("//a[@name='Purchase Order']"))).click().perform();
			driver.findElement(By.xpath("//img[@alt='Create Purchase Order...']")).click();
			driver.findElement(By.xpath("//input[@name='subject']")).sendKeys(purchage);
			driver.findElement(By.xpath("(//img[@alt='Select'])[1]")).click();
			
			Set<String> set0=driver.getWindowHandles();
	 		Iterator<String> it0=set0.iterator();
	 		while(it0.hasNext()){
	 		String windowId=it0.next();
	 		driver.switchTo().window(windowId);
	 		
	 		String actualurl=driver.getCurrentUrl();
	 		if(actualurl.contains("Contacts&action")) {
	 			break;
	 		}
	 		}
	 		
	 		driver.findElement(By.name("search_text")).sendKeys(vendorname);
	 		driver.findElement(By.name("search")).click();
	 		driver.findElement(By.xpath("//a[text()='"+vendorname+"']")).click();
	 		
	 		Set<String> set1=driver.getWindowHandles();
	 		Iterator<String> it1=set1.iterator();
	 		while(it1.hasNext()){
	 		String windowId=it1.next();
	 		driver.switchTo().window(windowId);
	 		String actualurl=driver.getCurrentUrl();
			if(actualurl.contains("PurchaseOrder&action")) {
				break;
			}
			}
	 		driver.findElement(By.name("bill_street")).sendKeys("Banglore");
	 		driver.findElement(By.name("ship_street")).sendKeys("Basavannagudi");
			  driver.findElement(By.xpath("//img[@id='searchIcon1']")).click();
			  Set<String> set=driver.getWindowHandles();
		 		Iterator<String> it=set.iterator();
		 		while(it.hasNext()){
		 		String windowId=it.next();
		 		driver.switchTo().window(windowId);
		 		
		 		String actualur2=driver.getCurrentUrl();
		 		if(actualur2.contains("Products&action")) {
		 			break;
		 		}
		 		}
		 		
		 		driver.findElement(By.name("search_text")).sendKeys(product);
		 		driver.findElement(By.name("search")).click();
		 		driver.findElement(By.xpath("//a[text()='"+product+"']")).click();
		 		
		 		Set<String> set2=driver.getWindowHandles();
		 		Iterator<String> it2=set2.iterator();
		 		while(it2.hasNext()){
		 		String windowId=it2.next();
		 		driver.switchTo().window(windowId);
		 		String actualur3=driver.getCurrentUrl();
				if(actualur3.contains("PurchaseOrder&action")) {
					break;
				}
		 		}
		 		driver.findElement(By.xpath("//input[@id='qty1']")).sendKeys("1");
		 		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
                System.out.println("PASS: Campain with product test case");
			     driver.quit();
	}

}
