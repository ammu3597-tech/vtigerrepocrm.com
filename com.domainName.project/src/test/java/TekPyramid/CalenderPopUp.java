package TekPyramid;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CalenderPopUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://ksrtc.in/");
		driver.findElement(By.xpath("//label[contains(text(),'Departure')]")).click();
		
		driver.findElement(By.xpath("//span[text()='November']/ancestor::div[@class='ui-datepicker-group ui-datepicker-group-first']/descendant::a[text()='27']")).click();
	}

}
