package testNG;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDP {
	@Test(dataProvider="getData")
	public void createContactTest(String firstName,String lastName) {
		System.out.println("FirstName :"+firstName+", LastName:"+lastName);
	}
	@DataProvider
	public Object[][] getData(){
		Object[][] objarr=new Object[3][2];
		objarr[0][0]="deepak";
		objarr[0][1]="H";
		objarr[1][0]="sam";
		objarr[1][1]="Hr";
		objarr[2][0]="jonn";
		objarr[2][1]="ht";
		return objarr;
	}

}
