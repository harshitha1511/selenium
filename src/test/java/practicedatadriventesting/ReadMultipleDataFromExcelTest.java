package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcelTest 
{
	public static void main(String[] args) throws Throwable, IOException
	{
			FileInputStream fis = new FileInputStream("C:\\Users\\harshitha reddy\\OneDrive\\Desktop\\advance\\selenium.xlsx");
			Workbook wb =WorkbookFactory.create(fis);
			Sheet sh =wb.getSheet("sheet1");

			int rowColumn = sh.getLastRowNum();
			
			for(int i=0;i<=rowColumn;i++)
			{
				Row row=sh.getRow(i);
				String col1Data=row.getCell(0).toString();
				String col2Data=row.getCell(1).toString();
				
				System.out.println(col1Data);
				System.out.println(col2Data);
			}
			wb.close();
			 
	}
}
