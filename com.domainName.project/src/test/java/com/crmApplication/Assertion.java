package com.crmApplication;

import org.openqa.selenium.By;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.domainName.Vtiger.ContactPage;
import com.domainName.Vtiger.CreateContactPage;
import com.domainName.Vtiger.Home;
import com.domainName.javautility.JavaUtility;

public class Assertion extends Basic{

@Test
public void createContactTest() throws Throwable {
		JavaUtility jv=new JavaUtility();
	    int randomnum=jv.randomnum();
	  String lastname=ex.getDataFromExcel("contact", 1, 1)+randomnum;
	Home hp=new Home(driver);
	hp.getContactLink().click();
	
	ContactPage con=new ContactPage(driver);
	con.getContact().click();
	
	CreateContactPage page=new CreateContactPage(driver);
	page.getLastname(lastname);
	
	String lastnames = driver.findElement(By.xpath("//td[@id='mouseArea_Last Name']")).getText();
	SoftAssert soft=new SoftAssert();
	soft.assertEquals(lastname, lastnames);
	
}
}