package Mock;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demoqa2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoqa.com/alertsWindows");
		
		Actions action=new Actions(driver);
		action.scrollByAmount(0, 400).perform();
		driver.findElement(By.xpath("//span[text()='Alerts']")).click();
         action.scrollByAmount(0, 400).perform();
		driver.findElement(By.xpath("//button[@id='promtButton']")).click();
		
		
		Alert ale=driver.switchTo().alert();
		ale.sendKeys("Amrutha");
		ale.accept();
		
		
		
	}

}
