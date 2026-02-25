package practicedatadriventesting;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest 
{
	public static void main(String[] args) throws Throwable, IOException
	{
		// step 1 : get the Excel path locatopn and java Object of the physical ExcelFile
		FileInputStream fis = new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\selenium.xlsx");
		
		// step 2 : open WorkBook in read Mode
		Workbook wb =WorkbookFactory.create(fis);
		
		// step 3 : get the control of the "org" sheet
		Sheet sh =wb.getSheet("org");
		
		// step 4 : get the control of the "1st" row
		Row row = sh.getRow(1);
		
		// step 5 : get the control of the "2nd" row cell and read the String data
		String data =row.getCell(3).getStringCellValue();
		
		System.out.println(data);
		
		// step 6 : close the WorkBook
		wb.close();
	}
	
	
}
