package testNG;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.domainNmae.generic.fileutility.ExcelUtillity;

public class GetProductInformationDP {
	@Test(dataProvider="getData")
	public void productInfo(String brand,String product) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in");
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(brand,Keys.ENTER);
	String ele=driver.findElement(By.xpath("//span[text()='"+product+"']")).getText();
  System.out.println(ele);
}
@DataProvider
public Object[][] getData() throws Throwable{
	ExcelUtillity elib=new ExcelUtillity();
	int rowCount=elib.getRowCount("product");
	Object[][] objarr=new Object[rowCount][2];
	for(int i=0;i<rowCount;i++) {
	objarr[i][0]=elib.getDataFromExcel("Product", i+1, 0);
	objarr[i][1]=elib.getDataFromExcel("Product", i+1, 1);
	}
	return objarr;
	
}
}