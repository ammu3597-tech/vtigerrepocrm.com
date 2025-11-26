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

public class CampaignWithLead {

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
	     
	     String lead=ex.getDataFromExcel("org", 1, 1);
	     String company=ex.getDataFromExcel("org", 1, 2);
	     String campName=ex.getDataFromExcel("org", 1, 3)+randomnum;
	    
	     
	       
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
			
			driver.findElement(By.xpath("//a[text()='Leads']")).click();
			driver.findElement(By.xpath("//img[@alt='Create Lead...']")).click();
			driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(lead);
			driver.findElement(By.xpath("//input[@name='company']")).sendKeys(company);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			Actions action=new Actions(driver);
			action.moveToElement(driver.findElement(By.xpath("//a[text()='More']"))).perform();
			action.moveToElement(driver.findElement(By.xpath("//a[text()='Campaigns']"))).click().perform();
			driver.findElement(By.xpath("//img[@title='Create Campaign...']")).click();
	        driver.findElement(By.name("campaignname")).sendKeys(campName);
	        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	          
	        action.moveToElement(driver.findElement(By.xpath("//a[text()='More Information']"))).perform();
	        action.moveToElement(driver.findElement(By.xpath("(//a[text()='Leads'])[2]"))).click().perform();
	         driver.findElement(By.xpath("//input[@title='Select Leads']")).click();
	         
	         Set<String> set0=driver.getWindowHandles();
	 		Iterator<String> it0=set0.iterator();
	 		while(it0.hasNext()){
	 		String windowId=it0.next();
	 		driver.switchTo().window(windowId);
	 		
	 		String actualurl=driver.getCurrentUrl();
	 		if(actualurl.contains("Leads&return_module")) {
	 			break;
	 		}
	 		}
	 		
	 		driver.findElement(By.name("search_text")).sendKeys(lead);
	 		driver.findElement(By.name("search")).click();
	 		driver.findElement(By.xpath("//a[text()=' "+lead+"']")).click();
	 		
	 		Set<String> set1=driver.getWindowHandles();
	 		Iterator<String> it1=set1.iterator();
	 		while(it1.hasNext()){
	 		String windowId=it1.next();
	 		driver.switchTo().window(windowId);
	 		String actualurl=driver.getCurrentUrl();
			if(actualurl.contains("CallRelatedList&module")) {
				break;
			}
			}
			

			String orgName = driver.findElement(By.xpath("//a[@id='1']")).getText();
			if(orgName.contains(lead)) {
			    System.out.println("PASS: Campain with lead test case");
			} else {
			    System.out.println("FAIL");
			}
			driver.quit();
			 
		 
	}

}
