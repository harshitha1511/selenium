package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrgTest 
{
	public static void main(String[] args) throws IOException, ParseException
	{
		// read common data from properties file
//		FileInputStream fis=new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\commondata.properties");
//	    Properties pObj=new Properties();
//	    pObj.load(fis);
	    
        //readthe data from JSON file
		JSONParser parser = new JSONParser();
		Object obj =parser.parse(new FileReader("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\appCommonData.json"));
		JSONObject map = (JSONObject)obj;
		
	    String BROWSER= map.get("browser").toString();
	    String URL=map.get("url").toString();
	    String userName=map.get("username").toString();
	    String passWord=(String) map.get("password").toString();
	    String timeout=(String) map.get("timeout").toString();
	    
	    //Generate the rando number
	    Random random=new Random();
	    int randoInt=random.nextInt();
	    
        FileInputStream fis1 = new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\selenium.xlsx");

		Workbook wb =WorkbookFactory.create(fis1);
		Sheet sh =wb.getSheet("org");
		Row row = sh.getRow(1);
		String orgName =row.getCell(2).toString() + randoInt;
		//System.out.println(data);
		wb.close();
	    
//	    System.out.println(BROWSER);
//	    System.out.println(URL);
		
//	    Scanner s=new Scanner(System.in);
//	    System.out.println("enter the Browser");
//	    
//	    String browser = s.next();
	    
	    // read testScript data from Excel file
	    
//	    
	    WebDriver driver=null;
	   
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
		
		driver.findElement(By.name("user_name")).sendKeys(userName);
		driver.findElement(By.name("user_password")).sendKeys(passWord);
		driver.findElement(By.id("submitButton")).click();
		
		// step 2 : navigate to Organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		// step 3 : click on "create Organization" Button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		// step 4 : enter all the details and create new Organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		driver.findElement(By.xpath(""));
		
		// step 5 : logout
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("sign Out")).click();
		driver.quit();
	}
}
