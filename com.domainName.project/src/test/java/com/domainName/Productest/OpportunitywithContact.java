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
import org.openqa.selenium.support.ui.Select;

import com.domainName.javautility.JavaUtility;
import com.domainNmae.generic.fileutility.ExcelUtillity;
import com.domainNmae.generic.fileutility.JsonUtility;

public class OpportunitywithContact {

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
			     
			     
			     String org=ex.getDataFromExcel("org", 1, 5)+randomnum;
			     String oper=ex.getDataFromExcel("org", 1, 6);
				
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
				
				driver.findElement(By.xpath("//input[@id='submitButton']")).click();
				
				
				driver.findElement(By.xpath("//a[text()='Contacts']")).click();
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				driver.findElement(By.name("lastname")).sendKeys(org);
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				String contact=driver.findElement(By.xpath("//span[@id='dtlview_Last Name']")).getText();
				
				driver.findElement(By.xpath("//td[@class='tabUnSelected']/a[text()='Opportunities']")).click();
				driver.findElement(By.xpath("//img[@alt='Create Opportunity...']")).click();
				driver.findElement(By.xpath("//input[@name='potentialname']")).sendKeys(oper);
				WebElement contactdropdown=driver.findElement(By.xpath("//select[@id='related_to_type']"));
				Select sel=new Select(contactdropdown);
				sel.selectByValue("Contacts");
				driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();
				Set<String>set1=driver.getWindowHandles();
				Iterator<String>it1=set1.iterator();
				while(it1.hasNext()) 
				{
					String windowID=it1.next();
					driver.switchTo().window(windowID);
					String actualurl=driver.getCurrentUrl();
					if(actualurl.contains("Contacts&action")) 
					{
						break;
					}
				
			    }
				
				driver.findElement(By.xpath("//input[@name='search_text']")).sendKeys(org);
				driver.findElement(By.xpath("//input[@name='search']")).click();
				driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();
				
				Set<String> set2=driver.getWindowHandles();
				Iterator<String> it2=set2.iterator();
				while(it2.hasNext()){
				String windowId=it2.next();
				driver.switchTo().window(windowId);
				
				String actualurl1=driver.getCurrentUrl();
				if(actualurl1.contains("Potentials&action")) 
					break;
				
				}
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				String orgName = driver.findElement(By.xpath("//a[@title='Contacts']")).getText();
				if(orgName.contains(org)) {
				    System.out.println("PASS: Opportunity with contact test case");
				} else {
				    System.out.println("FAIL");
				}
				driver.quit();

			}

		}


