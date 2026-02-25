//package practice.contacttest;
//
//import java.io.FileInputStream;
//import java.time.Duration;
//import java.util.Iterator;
//import java.util.Properties;
//import java.util.Random;
//import java.util.Set;
//
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//
//public class CreateContactWithOrgTest
//{
//	public static void main(String[] args) throws Throwable
//	{
//		 //read the data from properties file
//        FileInputStream fis=new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\commondata.properties");
//		Properties pObj=new Properties();
//		pObj.load(fis);
//		
//		String BROWSER=pObj.getProperty("browser");
//		String URL=pObj.getProperty("url");
//		String USERNAME=pObj.getProperty("username");
//		String PASSWORD=pObj.getProperty("password");
//	    
//	    //Generate the rando number
//	    Random random=new Random();
//	    int randoInt=random.nextInt(1000);
//	    
//        FileInputStream fis1 = new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\selenium.xlsx");
//
//		Workbook wb =WorkbookFactory.create(fis1);
//		Sheet sh =wb.getSheet("contact");
//		Row row = sh.getRow(6);
//		String orgName =row.getCell(2).toString() + randoInt;
//		String contactLastName=row.getCell(3).getStringCellValue();
//		wb.close();
//	    
////	    System.out.println(BROWSER);
////	    System.out.println(URL);
//		
////	    Scanner s=new Scanner(System.in);
////	    System.out.println("enter the Browser");
//		
////	    
////	    String browser = s.next();
//	    
//	    // read testScript data from Excel file
//	    
////	    
//	    WebDriver driver=null;
//	   
//	    //polymorphism
//	    if(BROWSER.equals("chrome"))
//	    {
//	    	driver=new ChromeDriver();
//	    }
//	    else if(BROWSER.equals("fireFox"))
//	    {
//	    	driver=new FirefoxDriver();
//	    }
//	    
//	    else if(BROWSER.equals("edge"))
//	    {
//	    	driver=new EdgeDriver();
//	    }
//	    
//	    else
//	    {
//	    	driver=new ChromeDriver();
//	    }
//	    //step 1 : login to application
//	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get(URL);
//		
//		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
//		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
//		driver.findElement(By.id("submitButton")).click();
//		
//		// step 2 : navigate to Organization module
//		driver.findElement(By.linkText("Organizations")).click();
//		
//		// step 3 : click on "create Organization" Button
//		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
//		
//		// step 4 : enter all the details and create new Organization
//		driver.findElement(By.name("accountname")).sendKeys(orgName);
//		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//		driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys("a");
//		
//		
//		//verify Header msg Expected Result
//		String headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//		if(headerInfo.contains(orgName))
//		{
//			System.out.println(orgName + "is created==PASS");
//		}
//		else
//		{
//			System.out.println(orgName + "is not created==FAIL");
//		}
//		
//		// step 5 : navigate to contact module
//		driver.findElement(By.linkText("Contacts")).click();
//		
//		// step 6 : click on "create Organization" Button
//		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
//		
//		// step 7 : enter all the details and create new Organization
//		driver.findElement(By.name("lastname")).sendKeys(contactLastName);
//		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
//		
//		//switch to child window
//		Set<String> set=driver.getWindowHandles();
//		Iterator<String> it=set.iterator();
//		
//		while(it.hasNext())
//		{
//			String windowId=it.next();
//			driver.switchTo().window(windowId); 
//			
//			String actURL=driver.getCurrentUrl();
//			if(actURL.contains("module=Accounts"))
//			{
//				break;
//			}
//		}
//		
//		driver.findElement(By.name("search_text")).sendKeys(orgName);
//		driver.findElement(By.name("search")).click();
//		driver.findElement(By.xpath("//a[text()='"+ orgName+"']")).click();
//		
//		
//		Set<String> set1=driver.getWindowHandles();
//        Iterator<String> it1=set1.iterator();
//		
//		while(it1.hasNext())
//		{
//			String windowId=it1.next();
//			driver.switchTo().window(windowId); 
//			
//			String actURL=driver.getCurrentUrl();
//			if(actURL.contains("Contacts&action"))
//			{
//				break;
//			}
//		}
//		
//		driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys("Hyderabad");
//		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//
//		//verify Header msg Expected Result
//	    headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//		if(headerInfo.contains(contactLastName))
//		{
//			System.out.println(contactLastName + "is created==PASS");
//		}
//		else
//		{
//			System.out.println(contactLastName + "is not created==FAIL");
//		}
//		
//		
//		//verify Header orgName into Expected Result
//		String actualOrgName=driver.findElement(By.id("mouseArea_Organization Name")).getText();
//		System.out.println(actualOrgName);
//		if(actualOrgName.equals(orgName))
//		{
//			System.out.println(orgName + "is created==PASS");
//		}
//		else
//		{
//			System.out.println(orgName + "is not created==FAIL");
//		}
//		
//		driver.quit();
//	}
//}
package practice.contacttest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateContactWithOrgTest
{
	public static void main(String[] args) throws Throwable
	{
		 //read the data from properties file
        FileInputStream fis=new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\commondata.properties");
		Properties pObj=new Properties();
		pObj.load(fis);
		
		String BROWSER=pObj.getProperty("browser");
		String URL=pObj.getProperty("url");
		String USERNAME=pObj.getProperty("username");
		String PASSWORD=pObj.getProperty("password");
	    
	    //Generate the rando number
	    Random random=new Random();
	    int randoInt=random.nextInt(1000);
	    
        FileInputStream fis1 = new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\selenium.xlsx");

		Workbook wb =WorkbookFactory.create(fis1);
		Sheet sh =wb.getSheet("contact");
		Row row = sh.getRow(6);
		String orgName =row.getCell(2).toString() + randoInt;
		String contactLastName=row.getCell(3).getStringCellValue();
		wb.close();
	    
	    WebDriver driver=null;
	   
	    //polymorphism
	    if("chrome".equalsIgnoreCase(BROWSER))
	    {
	    	driver=new ChromeDriver();
	    }
	    else if("fireFox".equalsIgnoreCase(BROWSER))
	    {
	    	driver=new FirefoxDriver();
	    }
	    else if("edge".equalsIgnoreCase(BROWSER))
	    {
	    	driver=new EdgeDriver();
	    }
	    else
	    {
	    	driver=new ChromeDriver();
	    }

	    //step 1 : login to application
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		// step 2 : navigate to Organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		// step 3 : click on "create Organization" Button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		// step 4 : enter all the details and create new Organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys("a");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify Header msg Expected Result
		String headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(orgName))
		{
			System.out.println(orgName + "is created==PASS");
		}
		else
		{
			System.out.println(orgName + "is not created==FAIL");
		}
		
		// step 5 : navigate to contact module
		driver.findElement(By.linkText("Contacts")).click();
		
		// step 6 : click on "create Organization" Button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		// step 7 : enter all the details and create new Organization
		driver.findElement(By.name("lastname")).sendKeys(contactLastName);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
		//switch to child window
		String parentId = driver.getWindowHandle();
		Set<String> set=driver.getWindowHandles();
		
		for(String windowId : set)
		{
			driver.switchTo().window(windowId);
			if(driver.getCurrentUrl().contains("module=Accounts"))
			{
				break;
			}
		}
		
		// search org in child window
		driver.findElement(By.name("search_text")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+ orgName+"']")).click();
		
		// switch back to parent window
		driver.switchTo().window(parentId);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		//verify Header msg Expected Result
	    headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(contactLastName))
		{
			System.out.println(contactLastName + "is created==PASS");
		}
		else
		{
			System.out.println(contactLastName + "is not created==FAIL");
		}
		
		//verify Header orgName into Expected Result
		String actualOrgName=driver.findElement(By.id("mouseArea_Organization Name")).getText();
		System.out.println(actualOrgName);
		if(actualOrgName.trim().equals(orgName))
		{
			System.out.println(orgName + "is created==PASS");
		}
		else
		{
			System.out.println(orgName + "is not created==FAIL");
		}
		
		driver.quit();
	}
}
