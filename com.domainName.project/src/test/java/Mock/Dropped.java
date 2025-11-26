package Mock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Dropped {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
		Actions action=new Actions(driver);
		action.scrollByAmount(0,1400).perform();
        WebElement element=driver.findElement(By.xpath("//input[@id=\"singleFileInput\"]"));
        element.sendKeys("C:/Users/ammu3/Downloads/Amrutha.pdf");
        
}
}