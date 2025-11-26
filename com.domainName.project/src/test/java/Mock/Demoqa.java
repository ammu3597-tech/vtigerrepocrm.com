package Mock;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Demoqa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable");
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoqa.com/");
		 Actions action=new Actions(driver);
	       action.scrollByAmount(0, 500).perform();
	driver.findElement(By.xpath("//h5[text()='Alerts, Frame & Windows']")).click();
	driver.findElement(By.xpath("//span[text()='Browser Windows']")).click();
	action.scrollByAmount(0, 500).perform();
	driver.findElement(By.xpath("//button[text()='New Window Message']")).click();
	String parent=driver.getWindowHandle();
	Set<String> child=driver.getWindowHandles();
	for(String window:child)
      
	{
		if(!window.contains(parent))
		{
			driver.switchTo().window(window);
		driver.close();
	
	}
	
	}	
		
		
	}

}
