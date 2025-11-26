package Mock;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Skincare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.clinique.in/");
	    WebElement element=driver.findElement(By.xpath("(//a[contains(text(),'Skincare')])[2]"));
		Actions action=new Actions(driver);
		action.moveToElement( element).perform();
		List<WebElement> skin=driver.findElements(By.className("gnav-desktop-sub-nav-category-title"));
		for(WebElement elements:skin)
		{
		   System.out.println(elements.getText());
		}
	}

}
