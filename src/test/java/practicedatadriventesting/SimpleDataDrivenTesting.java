package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SimpleDataDrivenTesting 
{
	public static void main(String[] args) throws IOException
	{
		//Step 1 : get the java representation object of the physical file
		FileInputStream fis=new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\commondata.properties");
		
		//Step 2 : using Properties class,load all the keys
		Properties pObj=new Properties();
		pObj.load(fis);
		
		//Step 3 : get the value based on key
		System.out.println(pObj.getProperty("url"));
	}
}
