package practicedatadriventesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJsonTest 
{
	public static void main(String[] args) throws Throwable, IOException, ParseException
	{
		// step 1 : parse Json Physical fie into Java Object using JsonParse class
		
		JSONParser parser = new JSONParser();
		Object obj =parser.parse(new FileReader("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\appCommonData.json"));
		
		// step 2 : convert java object into JsonObject usimg down casting
		JSONObject map = (JSONObject)obj;
		
		// step 3 : get the value from json file using key
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout"));
	}
}
