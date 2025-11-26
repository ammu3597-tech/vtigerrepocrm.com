package com.domainName.Vtiger;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.domainNmae.generic.webdriverutility.WebDriverUtility;

public class CreateContactPage {
	WebDriver driver;
	public CreateContactPage(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="lastname")
	private WebElement Lastname;
	@FindBy(name="support_start_date")
	private WebElement startDate;
	@FindBy(name="support_end_date")
	private WebElement endDate;
	@FindBy(xpath="//input[@name='account_name']/following-sibling::img")
	private WebElement orgplus;
	@FindBy(name="search_text")
	private WebElement search;
	@FindBy(name="search")
	private WebElement searchB;
	
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement save;
	
	public void getLastname(String lastname) {
		Lastname.sendKeys(lastname);
		save.click();
	}
	public void getLastname(String lastname,String startdate,String enddate) {
		Lastname.sendKeys(lastname);
		startDate.clear();
		startDate.sendKeys(startdate);
		endDate.clear();
		endDate.sendKeys(enddate);
		
		save.click();
	}
	public void getLastnamewithorg(String lastname,String org) {
		Lastname.sendKeys(lastname);
		orgplus.click();
		 
		WebDriverUtility wbs=new WebDriverUtility();
		
		wbs.SwitchToBrowserTab(driver, "Accounts&action");
		search.sendKeys(org);
		searchB.click();
		driver.findElement(By.xpath("//a[text()='"+org+"']")).click();
		wbs.SwitchToBrowserTab(driver, "Contacts&action");
		save.click();
	}
}

