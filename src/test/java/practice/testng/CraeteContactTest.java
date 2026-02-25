package practice.testng;

import org.testng.annotations.Test;

public class CraeteContactTest 
{
	@Test(priority = 1)
	public void login()
	{
		System.out.println("execute login");
		System.out.println("execute navigate to Contact");
		System.out.println("execute Create contact");
		System.out.println("execute verify Contact");
		System.out.println("execute logout");
	}
	
	@Test(priority = 2)
	public void navigateToContactTest()
	{
		System.out.println("navigateToContactTest");
	}
	
	@Test(priority = 3)
	public void createContactTest()
	{
		System.out.println("createContactTest");
	}
	
	
}
