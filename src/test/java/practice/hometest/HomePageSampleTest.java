package practice.hometest;

import java.lang.reflect.Method;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import junit.framework.Assert;

public class HomePageSampleTest 
{
	@Test
	public void homePageTest(Method mtd)
	{
		Reporter.log(mtd.getName()+" Test Start");
		//SoftAssert assertObj=new SoftAssert();
		Reporter.log("Step-1",true);
		Reporter.log("Step-2",true);
		//Hard Assert
		//Assert.assertEquals("Home", "Home");
		Reporter.log("Step-3",true);
		//assertObj.assertEquals("Title", "Title");
		Reporter.log("Step-4",true);
		//assertObj.assertAll();
		Reporter.log(mtd.getName()+" Test ends");
	}
	
	@Test
	public void verifyLogoHomePageTest(Method mtd)
	{
		Reporter.log(mtd.getName()+" Test Start");
		//SoftAssert assertObj=new SoftAssert();
		Reporter.log("Step-1",true);
		Reporter.log("Step-2",true);
		//Assert.assertTrue(true);
		Reporter.log("Step-3",true);
		Reporter.log("Step-4",true);
		//assertObj.assertAll();
		Reporter.log(mtd.getName()+" Test ends");
		//assertObj.assertAll();
	}
}
