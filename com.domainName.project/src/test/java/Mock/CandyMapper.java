package Mock;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CandyMapper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://candymapper.com/");
		driver.findElement
		(By.xpath("//div[@class='x-el x-el-div c1-1 c1-2 c1-r c1-49 c1-5h c1-5i c1-5f c1-12 c1-u c1-ex c1-b1 c1-b c1-c c1-d c1-e c1-f c1-g'] ")).click();
	     driver.switchTo().frame(driver.findElement(By.id("iframe-undefined12")));
	     
	     WebElement ele=driver.findElement(By.id("tCounty"));
	     
	   Select select=new Select(ele);
	   select.selectByVisibleText("Avon");
	   
      
	}

}
