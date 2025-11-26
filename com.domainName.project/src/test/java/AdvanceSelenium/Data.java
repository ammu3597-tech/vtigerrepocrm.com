package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Data {

	public static void main(String[] args) throws IOException  {
		// TODO Auto-generated method stub
		//get the java representation object of the physical file
		FileInputStream fis=new FileInputStream("C:\\Users\\ammu3\\Desktop\\data.Properties");
		//create an object for properties and load all the keys
		Properties pObj=new Properties();
		pObj.load(fis);
		//read the value
		System.out.println(pObj.getProperty("url"));
		/*
		 * String URL=pObj.getProperty("url"); String
		 * USERNAME=pObj.getProperty("username"); String
		 * PASSWORD=pObj.getProperty("password");
		 */
		
		/*
		 * WebDriver driver=null; if(BROWSER.equals("chorme")) { driver=new
		 * ChromeDriver(); }else if(BROWSER.equals("firefox")) { driver=new
		 * FirefoxDriver(); }else if(BROWSER.equals("Edge")) { driver=new EdgeDriver();
		 * }else { driver=new ChromeDriver(); } driver.get(URL);
		 */
		
		  /*driver.findElement(By.name("username")).sendKeys(USERNAME);
		 * driver.findElement(By.name("password")).sendKeys(PASSWORD); driver.find
		 //Element(By.xpath("//button[text()='login']")).click();
*/	}

}
