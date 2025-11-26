package com.crmApplication;

import org.openqa.selenium.By;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.domainName.Vtiger.ContactPage;
import com.domainName.Vtiger.CreateContactPage;
import com.domainName.Vtiger.CreateOrg;
import com.domainName.Vtiger.CreateOrgpage;
import com.domainName.Vtiger.Home;
import com.domainName.javautility.JavaUtility;



public class Createcontact extends Basic {
	@Test(groups="ST")@Parameters("Browser")
	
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
	String orgName = driver.findElement(By.xpath("//td[@id='mouseArea_Last Name']")).getText();
	if(orgName.contains(lastname)) {
	    System.out.println("PASS: Opportunity with contact test case");
	} else {
	    System.out.println("FAIL");
	}
	}
    @Test(groups="RT")@Parameters("Browser")
	public void createContactWithDate() throws Throwable {
		JavaUtility jv=new JavaUtility();
	    int randomnum=jv.randomnum();
	  String lastnames=ex.getDataFromExcel("contact", 1, 1)+randomnum;
	Home hp=new Home(driver);
	hp.getContactLink().click();
	ContactPage con=new ContactPage(driver);
	con.getContact().click();
	
	String startdates=jv.Date();
	String enddates=jv.getCalender(20);
	 CreateContactPage contact=new CreateContactPage(driver);
	 contact.getLastname(lastnames, startdates, enddates);
	String orgName = driver.findElement(By.xpath("//td[@id='mouseArea_Last Name']")).getText();
	if(orgName.contains(lastnames)) {
	    System.out.println("PASS: Opportunity with contact test case");
	} else {
	    System.out.println("FAIL");
	}
	
	}
	
	
	
}
