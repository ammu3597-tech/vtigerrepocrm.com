package TekPyramid;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class goiboi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String monthAndYear="June 2026";
		int date=25;
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");
       WebDriver driver=new ChromeDriver(options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.goibibo.com/");
	driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
	driver.findElement(By.xpath("//input[@id='departure']")).click();
	for(;;) {
		try {
			driver.findElement(By.xpath("//div[text()='"+monthAndYear+"']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='"+date+"']")).click();
			break;
		}
		catch(Exception e) {
			driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
		}
	}
	
	}

}
