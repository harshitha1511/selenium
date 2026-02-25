package practice.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CreateOrganizationWithIndustriesTest {

	public static void main(String[] args) throws Throwable, IOException, ParseException 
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
			    int randomInt=random.nextInt(1000);
			    
		        FileInputStream fis1 = new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\selenium.xlsx");

				Workbook wb =WorkbookFactory.create(fis1);
				Sheet sh =wb.getSheet("org");
				Row row = sh.getRow(4);
				String orgName =row.getCell(2).toString() + randomInt;
				String industry=row.getCell(3).toString();
				String type=row.getCell(4).toString();
				//System.out.println(data);
				wb.close();
			    
//			    System.out.println(BROWSER);
//			    System.out.println(URL);
				
//			    Scanner s=new Scanner(System.in);
//			    System.out.println("enter the Browser");
//			    
//			    String browser = s.next();
			    
			    // read testScript data from Excel file
			    
//			    
			    WebDriver driver=null;
			   
			    //polymorphism
			    if(BROWSER.equals("chrome"))
			    {
			    	driver=new ChromeDriver();
			    }
			    else if(BROWSER.equals("fireFox"))
			    {
			    	driver=new FirefoxDriver();
			    }
			    
			    else if(BROWSER.equals("edge"))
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
				
				WebElement we=driver.findElement(By.name("industry"));
				
				Select select1=new Select(we);
				select1.selectByVisibleText(industry);
				
				WebElement we1=driver.findElement(By.name("accounttype"));
				Select sel2=new Select(we1);
				sel2.selectByVisibleText(type);
				
				driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys("a");
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//				
//				
//				//verify Header msg Expected Result
//				String headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//				if(headerInfo.contains(orgName))
//				{
//					System.out.println(orgName + "is created==PASS");
//				}
//				else
//				{
//					System.out.println(orgName + "is not created==FAIL");
//				}
//				
//				
				//verify the industries and type info
				String actualIndustries=driver.findElement(By.id("dtlview_Industry")).getText();
				if(actualIndustries.equals(industry))
				{
					System.out.println(industry + "is verified==PASS");
				}
				else
				{
					System.out.println(industry + "is not verified==FAIL");
				}
				
				String actualType=driver.findElement(By.id("dtlview_Type")).getText();
				if(actualType.equals(type))
				{
					System.out.println(type + "is verified==PASS");
				}
				else
				{
					System.out.println(type + "is not verified==FAIL");
				}
//				
				// step 5 : logout
//				Actions action = new Actions(driver);
//				action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
//				driver.findElement(By.linkText("sign Out")).click();
				driver.quit();
	}

}
