package com.domainNmae.generic.webdriverutility;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {
	public void SwitchToBrowserTab(WebDriver driver,String particularurl) {
		Set<String> set=driver.getWindowHandles();
		Iterator<String> it=set.iterator();
		while(it.hasNext()){
		String windowId=it.next();
		driver.switchTo().window(windowId);
		
		String actualurl=driver.getCurrentUrl();
		if(actualurl.contains(particularurl)) 
			break;
	}
		}
}
