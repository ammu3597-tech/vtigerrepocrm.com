package com.domainName.Vtiger;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.domainNmae.generic.webdriverutility.ExplicitWait;

public class Login {
	WebDriver driver;
	public Login(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="user_name")
	private WebElement usernameedt;

	@FindBy(name="user_password")
	private WebElement pswedt;
	
	@FindBy(id="submitButton")
	private WebElement submitedt;
	
	
   
  public WebElement getUsernameedt() {
		return usernameedt;
	}



	public WebElement getPswedt() {
		return pswedt;
	}



	public WebElement getSubmitedt() {
		return submitedt;
	}
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement admin;
	
	@FindBy(xpath="//a[text()='Sign Out']")
	private WebElement signout;


public WebElement getAdmin() {
		return admin;
	}



	public WebElement getSignout() {
		return signout;
	}
  @FindBy(xpath="//input[@name='Duplicate']")
  private WebElement duplicate;
  


public WebElement getDuplicate() {
	return duplicate;
}



public void login(String username,String psw) {
      
	  usernameedt.sendKeys(username);
	  pswedt.sendKeys(psw);
	  submitedt.click();
}

	public void logout() {
//		ExplicitWait wait=new ExplicitWait();
//		wait.webDriverWait(driver, duplicate);
	    Actions act = new Actions(driver);
	    act.moveToElement(admin).perform();
	    signout.click();

	}
	
}

