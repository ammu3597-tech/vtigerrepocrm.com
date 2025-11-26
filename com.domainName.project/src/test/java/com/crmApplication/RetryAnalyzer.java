package com.crmApplication;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.dominName.listenerUtility.ListImpClass.class)
public class RetryAnalyzer extends Basic{
	@Test
	public void CreateInvoiceTest() {
		System.out.println("Execute text");
		String actitile=driver.getTitle();
		Assert.assertEquals(actitile, "Login");
		System.out.println("Step-1");
		System.out.println("Step-2");
	}
	@Test
	public void CreateTest() {
		System.out.println("Execute text");
		System.out.println("Step-1");
		System.out.println("Step-2");

}
}