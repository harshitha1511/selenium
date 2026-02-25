package practice.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateContactWithSupportDateTest 
{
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
			    int randoInt=random.nextInt(1000);
			    
		        FileInputStream fis1 = new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\selenium.xlsx");

				Workbook wb =WorkbookFactory.create(fis1);
				Sheet sh =wb.getSheet("contact");
				Row row = sh.getRow(4);
				String lastName =row.getCell(2).toString() + randoInt;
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
				driver.findElement(By.linkText("Contacts")).click();
				
				// step 3 : click on "create Organization" Button
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				
				// step 4 : enter all the details and create new Organization
				
				Date date=new Date();
				
				SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
				String startDate=sim.format(date);
			
				
				Calendar cal=sim.getCalendar();
				cal.add(Calendar.DAY_OF_MONTH, 30);
				String endDate=sim.format(cal.getTime());
				
				driver.findElement(By.name("lastname")).sendKeys(lastName);
				
				driver.findElement(By.name("support_start_date")).clear();
				driver.findElement(By.name("support_start_date")).sendKeys(startDate);
				
				driver.findElement(By.name("support_end_date")).clear();
				driver.findElement(By.name("support_end_date")).sendKeys(endDate);

				//driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys("a");
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				
				//verify Header phone number into Expected Result
				String actualLastName=driver.findElement(By.id("dtlview_Last Name")).getText();
				if(actualLastName.equals(lastName))
				{
					System.out.println(lastName + " is created==PASS");
				}
				else
				{
					System.out.println(lastName + " is not created==FAIL");
				}
				
//				// step 5 : logout
//				Actions action = new Actions(driver);
//				action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
//				driver.findElement(By.linkText("sign Out")).click();
				driver.quit();
	}
}
