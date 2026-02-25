package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContactWihDataProviderTest 
{
	@Test(dataProvider="getData")
	public void createContactTest(String firstName,String lastName)
	{
		System.out.println("FistName : " +firstName + ",LastName : "+lastName);
	}
	
	@DataProvider
	public Object[][] getData()
	{
		Object[][] obj=new Object[3][2];
		obj[0][0]="Harshitha";
		obj[0][1]="hr";
		
		obj[1][0]="John";
		obj[1][1]="jordan";
		
		obj[2][0]="Ram";
		obj[2][1]="charan";
		
		return obj;
		
	}
}
