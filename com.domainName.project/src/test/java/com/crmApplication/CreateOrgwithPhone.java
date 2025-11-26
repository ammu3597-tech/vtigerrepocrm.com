package com.crmApplication;

import org.testng.annotations.Test;

import com.domainName.Vtiger.ContactPage;
import com.domainName.Vtiger.CreateContactPage;
import com.domainName.Vtiger.CreateOrg;
import com.domainName.Vtiger.CreateOrgpage;
import com.domainName.Vtiger.Home;
import com.domainName.javautility.JavaUtility;
import com.domainNmae.generic.fileutility.ExcelUtillity;



public class CreateOrgwithPhone extends Basic {
	@Test
	public void createOrgwithindustryTest() throws Throwable {
		JavaUtility jv=new JavaUtility();
	    int randomnum=jv.randomnum();
	    ExcelUtillity er=new ExcelUtillity();
	    String org=er.getDataFromExcel("org", 1, 1)+randomnum;
	    String phone=er.getDataFromExcel("org", 5, 3).toString();
		
	Home home=new Home(driver);
	home.getOrganizationLink().click();
	
	CreateOrg co=new CreateOrg(driver);
	co.getorg().click();
	
	CreateOrgpage cp=new CreateOrgpage(driver);
	cp.getOrgWithPhone(org, phone);
	System.out.println("Executed");
	}
	@Test
	public void createContactWithOrgTest() throws Throwable {
		JavaUtility jv=new JavaUtility();
	    int randomnum=jv.randomnum();
	    String org=ex.getDataFromExcel("org", 1, 1)+randomnum;
	  String lastnames=ex.getDataFromExcel("contact", 1, 1)+randomnum;
	Home hp=new Home(driver);
	hp.getOrganizationLink().click();
	 
	CreateOrg corg=new CreateOrg(driver);
	corg.getorg().click();
	
	CreateOrgpage page=new CreateOrgpage(driver);
	page.getOrg(org);
	
	hp.getContactLink().click();
	
	ContactPage con=new ContactPage(driver);
	con.getContact().click();
	
	CreateContactPage contact=new CreateContactPage(driver);
	 contact.getLastnamewithorg(lastnames, org);
	
	 	}
}
