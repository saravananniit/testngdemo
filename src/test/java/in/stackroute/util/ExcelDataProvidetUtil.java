package in.stackroute.util;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvidetUtil {

	private ExcelDataProvidetUtil() {
	}

	public static Object[][] readDataFromExcel() {
		Object[][] testData = null;
		String fileLocation = System.getProperty("user.dir") + "/src/test/resources/SauceLabs.xlsx";
		try {
			FileInputStream fileInputStream = new FileInputStream(fileLocation);
			XSSFWorkbook xssfWorkbook = new XSSFWorkbook(fileInputStream);
			
			//get the Sheet from the Work.book
			Sheet sheet=xssfWorkbook.getSheet("LOGIN");
			//get the total no of rows
			int rows=sheet.getLastRowNum();
			testData=new Object[rows][2];
			
//			DataFormatter dataFormatter=new DataFormatter();
			
//			for(int currentRow=1; currentRow <=rows;currentRow++ )
//			{
			//	Row  row=sheet.getRow(currentRow);
			Row  row=sheet.getRow(1);
				testData[0][0]=row.getCell(1).getStringCellValue();   //username
				testData[0][1]=row.getCell(2).getStringCellValue();   //password
//				testData[currentRow -1][1]= dataFormatter.formatCellValue(row.getCell(2));  //dealing with non-string values
//			}
			// HSSFWorkbook - .xls
			// XSSFWorkbook - .xlsx
			
			xssfWorkbook.close();
			fileInputStream.close();
			
		} catch (IOException exe) {
			exe.printStackTrace();
		}
		return testData;
	}
	
	public static Object[][] readDataFromCheckoutSheet() {
		Object[][] testData = null;
		String fileLocation = System.getProperty("user.dir") + "/src/test/resources/SauceLabs.xlsx";
		try {
			FileInputStream fileInputStream = new FileInputStream(fileLocation);
			XSSFWorkbook xssfWorkbook = new XSSFWorkbook(fileInputStream);
			
			//get the Sheet from the Work.book
			Sheet sheet=xssfWorkbook.getSheet("CHECKOUT");
			//get the total no of rows
			int rows=sheet.getLastRowNum();
			testData=new Object[rows][3];
			
			DataFormatter dataFormatter=new DataFormatter();
			
			
				Row  row=sheet.getRow(1);
				testData[0][0]=row.getCell(0).getStringCellValue();  
				testData[0][1]=row.getCell(1).getStringCellValue();   
				testData[0][2]= dataFormatter.formatCellValue(row.getCell(2));  //dealing with non-string values
			
			xssfWorkbook.close();
			fileInputStream.close();
			
		} catch (IOException exe) {
			exe.printStackTrace();
		}
		return testData;
	}
	
	
	
	
	
}
