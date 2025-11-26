package Mock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowOpen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		SearchContext search=driver.findElement(By.xpath("(//div[@class='my-3'])[1]")).getShadowRoot();
		driver.findElement(By.cssSelector("input[placeholder='Enter your username']")).sendKeys("Amrutha",Keys.TAB,"AMrutha@1234",Keys.ENTER);
	 
	}

}
