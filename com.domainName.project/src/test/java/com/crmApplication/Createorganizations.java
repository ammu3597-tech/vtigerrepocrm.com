package com.crmApplication;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.domainName.Vtiger.CreateOrg;
import com.domainName.Vtiger.CreateOrgpage;
import com.domainName.Vtiger.Home;
import com.domainName.javautility.JavaUtility;
import com.domainNmae.generic.fileutility.ExcelUtillity;


public class Createorganizations extends Basic {
 @Test(groups="RT")@Parameters("Browser")
 public void createOrgTest() throws Throwable {
		JavaUtility jv=new JavaUtility();
	    int randomnum=jv.randomnum();
	    String org=ex.getDataFromExcel("org", 1, 1)+randomnum;

	Home hp=new Home(driver);
	hp.getOrganizationLink().click();
	  
	CreateOrg corg=new CreateOrg(driver);
	corg.getorg().click();
	
	CreateOrgpage page=new CreateOrgpage(driver);
	page.getOrg(org);
	
 }
 
 @Test(groups="ST")@Parameters("Browser")
	public void createOrgwithindustryTest() throws Throwable {
		JavaUtility jv=new JavaUtility();
	    int randomnum=jv.randomnum();
	    ExcelUtillity er=new ExcelUtillity();
	    String org=er.getDataFromExcel("org", 1, 1)+randomnum;
	    String industry=er.getDataFromExcel("org", 3, 3);
		
	Home home=new Home(driver);
	home.getOrganizationLink().click();
	
	CreateOrg co=new CreateOrg(driver);
	co.getorg().click();
	
	CreateOrgpage cp=new CreateOrgpage(driver);
	cp.getOrgIndustry(org, industry);
	System.out.println("Executed");
	}

}
 
	 
	 
	 
	 
 

