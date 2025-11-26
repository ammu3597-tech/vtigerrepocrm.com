package testNG;

import org.testng.annotations.Test;

public class DependsOnMethods {
	@Test
	public void createOrderTest() {
		System.out.println("order created");
		
	}
	@Test(dependsOnMethods="createOrderTest")
	public void BillingorderTest() {
		System.out.println("Billing order created");
		
	}

}
