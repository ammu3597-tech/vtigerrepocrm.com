package Mock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//span[text()='Fashion']")).click();
		WebElement  men=driver.findElement(By.xpath("//span[text()='Men']"));
		Actions action=new Actions(driver);
		action.moveToElement(men).perform();
		
		WebElement top=driver.findElement(By.xpath("//a[@title='Top wear']"));
        action.moveToElement(top).perform();
        driver.findElement(By.xpath("//a[text()='T-Shirts']")).click();
        
	}

}
