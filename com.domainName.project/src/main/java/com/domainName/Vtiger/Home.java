package com.domainName.Vtiger;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home {

		public WebDriver driver;
		public Home(WebDriver driver) {
			this.driver =driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(linkText="Organizations")
		private WebElement organizationLink;

		@FindBy(linkText="More")
		private WebElement MoreLink;
		

		@FindBy(xpath="//a[text()='Contacts']")
		private WebElement contactLink;
		
		public WebElement getOrganizationLink() {
			return organizationLink;
		}

		
		public WebElement getMoreLink() {
			return MoreLink;
		}
		
		public WebElement getContactLink() {
			return contactLink;
		}

		
		
		
		
		
		

}
