package com.crmApplication;

import java.io.FileNotFoundException;
import java.time.Duration;

import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.domainName.Vtiger.Login;
import com.domainName.generic.databaseutility.DataBaseUtility;
import com.domainNmae.generic.fileutility.ExcelUtillity;
import com.domainNmae.generic.fileutility.JsonUtility;

public class Basic {
	public JsonUtility js = new JsonUtility();
	public ExcelUtillity ex = new ExcelUtillity();
	public DataBaseUtility db=new DataBaseUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
    @BeforeSuite(groups= "ST")
    public void configBS() {
    	System.out.println("get DB connection");
    	db.getDataBaseConnetion("jdbc:mysql://49.249.28.218:3307/Ninza_HRM", "root", "root");
    }
    
	@BeforeClass(groups= "ST")
	public void configBC() throws FileNotFoundException, ParseException, Throwable {
		System.out.println("Lanch Browser");
		String browser =js.getDataFromJsonUtility("browser");

		if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
	}

	@BeforeMethod(groups= "ST")
	public void configBM() throws FileNotFoundException, ParseException, Throwable {
		System.out.println("login ");
		String URL = js.getDataFromJsonUtility("url");
		String USN = js.getDataFromJsonUtility("username");
		String PSW = js.getDataFromJsonUtility("password");

		driver.get(URL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
		Login login = new Login(driver);
		login.login(USN, PSW);

	}

	@AfterMethod(groups= "ST")
	public void configAF() {
		System.out.println("logout");
		Login logout = new Login(driver);
		logout.logout();

	}

	@AfterClass(groups= "ST")
	public void configAc() {
		System.out.println("close Browser");
		driver.quit();
	}
	@AfterSuite(groups= "ST")
	public void confifAS() {
		System.out.println("close Bb");
		db.closeDataBaseConnetion();
		
	}
	

}
