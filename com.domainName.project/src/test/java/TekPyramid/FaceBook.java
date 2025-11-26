package TekPyramid;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class FaceBook {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Iphone16",Keys.ENTER);
		List<WebElement> mobiles=driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		for(WebElement mobile:mobiles)
		{
			System.out.println(mobile.getText());
		}
		TakesScreenshot s=(TakesScreenshot)driver;
		File src=s.getScreenshotAs(OutputType.FILE);
		File drc=new File("C:\\Users\\ammu3\\newTP\\eclipse-workspace\\com.domainName.project\\Screenshots\\image.png");
		Files.copy(src, drc);
		

	}

}
