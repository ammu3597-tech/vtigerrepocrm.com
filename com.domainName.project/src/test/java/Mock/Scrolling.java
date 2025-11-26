package Mock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Scrolling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement scroll=driver.findElement(By.xpath("//h2[text()='Scrolling DropDown']"));
		Actions action=new Actions(driver);
		action.scrollToElement(scroll).perform();
		driver.findElement(By.xpath("//input[@placeholder='Select an item']")).click();
	    driver.findElement(By.xpath("//div[text()='Item 10']")).click();
	

	}

}
