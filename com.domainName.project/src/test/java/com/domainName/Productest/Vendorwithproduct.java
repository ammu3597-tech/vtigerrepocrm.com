package com.domainName.Productest;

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

public class Vendorwithproduct {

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
	     String product=ex.getDataFromExcel("org", 1, 4);
	     
	     
	       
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
		 
			Actions action =new Actions(driver);
			action.moveToElement(driver.findElement(By.xpath("//a[text()='More']"))).perform();
			action.moveToElement(driver.findElement(By.xpath("//a[text()='Vendors']"))).click().perform();
			
			driver.findElement(By.xpath("//img[@alt='Create Vendor...']")).click();
			driver.findElement(By.xpath("//input[@name='vendorname']")).sendKeys(vendorname);
			driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
			
			driver.findElement(By.xpath("//a[@href='index.php?module=Products&action=index']")).click();
			driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
			driver.findElement(By.name("productname")).sendKeys(product);
			driver.findElement(By.xpath("//img[@alt='Select']")).click();
			
			Set<String> set1=driver.getWindowHandles();
			Iterator<String> it1=set1.iterator();
			while(it1.hasNext()){
			String windowId=it1.next();
			driver.switchTo().window(windowId);
			
			String actualurl1=driver.getCurrentUrl();
			if(actualurl1.contains("Vendors&action")) {
				break;
			}
			}
			
			driver.findElement(By.name("search_text")).sendKeys(vendorname);
			driver.findElement(By.name("search")).click();
			driver.findElement(By.xpath("//a[text()='"+vendorname+"']")).click();
			
			
			Set<String> set2=driver.getWindowHandles();
			Iterator<String> it2=set2.iterator();
			while(it2.hasNext()){
			String windowId=it2.next();
			driver.switchTo().window(windowId);
			
			String actualurl=driver.getCurrentUrl();
			if(actualurl.contains("Products&action")) 
				break;
			
			}
			
			driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

			String orgName = driver.findElement(By.xpath("//td[@id='mouseArea_Vendor Name']")).getText();
			if(orgName.contains(vendorname)) {
			    System.out.println("PASS: vendor with product test case");
			} else {
			    System.out.println("FAIL");
			}
			driver.quit();

}
}
