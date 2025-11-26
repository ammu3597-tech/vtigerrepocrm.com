package com.domainName.Vtiger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateOrgpage {
	WebDriver driver;
	public CreateOrgpage(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="accountname")
	private WebElement orgName;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement save;
	
	@FindBy(name="industry")
	private WebElement industryLink;
	
	@FindBy(id="phone")
	private WebElement phonenumber;
	
	public WebElement getPhonenumber() {
		return phonenumber;
	}
	public void getOrg(String orgname) {
		orgName.sendKeys(orgname);
		save.click();
	}
	public void getOrgWithPhone(String orgname,String phone) {
		orgName.sendKeys(orgname);
		phonenumber.sendKeys(phone);
		save.click();
	}
	
	public void getOrgIndustry(String orgname,String industry) {
		orgName.sendKeys(orgname);
		
		Select sele=new Select(industryLink);
		sele.selectByContainsVisibleText(industry);
		save.click();
	}
}
