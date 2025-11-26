package vtiger;

import java.io.FileNotFoundException;
import java.time.Duration;

import org.json.simple.parser.ParseException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.domainName.Vtiger.Login;
import com.domainName.javautility.JavaUtility;
import com.domainNmae.generic.fileutility.ExcelUtillity;
import com.domainNmae.generic.fileutility.JsonUtility;

public class VTigerSc1 {
	
 @Test
  public void createOrganization() throws FileNotFoundException, ParseException, Throwable {
 JsonUtility js=new JsonUtility();
 String Browser= js.getDataFromJsonUtility("browser");
 String URL= js.getDataFromJsonUtility("url");
 String USN= js.getDataFromJsonUtility("username");
 String PSW= js.getDataFromJsonUtility("password");
 
JavaUtility jv=new JavaUtility();
int randomnum=jv.randomnum();
ExcelUtillity ex=new ExcelUtillity();

String orgName=ex.getDataFromExcel("org", 4, 2)+randomnum;
String campName=ex.getDataFromExcel("org", 1, 3)+randomnum;


 
 WebDriver driver=null;
 if(Browser.equals("firefox")) {
		driver=new FirefoxDriver();
	}else {
		driver=new ChromeDriver();
	}
	driver.get(URL);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	Login login=new Login(driver);
	login.login(USN, PSW);
	
	
	 
	
 }	

}
