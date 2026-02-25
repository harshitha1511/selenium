package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContactWithDataProviderTest2 
{
		@Test(dataProvider="getData")
		public void createContactTest(String firstName,String lastName,long phoneNumber)
		{
			System.out.println("FistName : " +firstName + ",LastName : "+lastName +", Phonenumber : "+phoneNumber);
		}
		
		@DataProvider
		public Object[][] getData()
		{
			Object[][] obj=new Object[3][3];
			obj[0][0]="Harshitha";
			obj[0][1]="hr";
			obj[0][2]=9898449303l;
			
			obj[1][0]="John";
			obj[1][1]="jordan";
			obj[1][2]=9898449566l;
			
			obj[2][0]="Ram";
			obj[2][1]="charan";
			obj[2][2]=98985553245l;
			
			return obj;
			
		}

}
