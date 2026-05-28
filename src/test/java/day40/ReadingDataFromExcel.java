package day40;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/*
 * 
      Read data from excel sheet 
 ************* Theory ****************
 Add dependencies to get read the data from Excel
 1. 1st dependency is Apache POI
 2. 2nd dependency is Apache POI-OOxml
 * These dependences are derived from Apachi due to which we will get some additional 
 class, methods to deal with excel sheet
 * Excel file contains ---->Excel file--->Workbook--->Sheet--->Rows--->Cells
 * We can open the Excel file in 2 ways
 1.Read format-->FileInputStream
 2.writing format-->FileOutputStream
 
 * Inorder to open any files such as excel, notepad, properties file etc 
 we use FileInputStream & FileOutputStream, these are derived from java itself.  
 
 * Apache POI introduce below classes
	XSSFWorkbook--- workbook
	XSSFSheet--- sheet
	XSSFROW--- row
	XSSFCell--- cell
***********************************
*
*/
 
//  Excel file contains ---->Excel file--->Workbook--->Sheet--->Rows--->Cells

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
//		FileInputStream file = new FileInputStream(System.getProperty("User.dir")+"/Testing Data.xlsx");	
		FileInputStream file = new FileInputStream("/Users/KiranKumar/eclipse-workspace/kiran_selenium_webdriver/Testdata/Testing Data.xlsx");

		// System.getProperty("User.dir") is used to get the current directory
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);  
		// this is a class provided by ApachiPOI this will extract the work book from file
		
		XSSFSheet sheet= workbook.getSheet("Sheet1"); 
		// it's a method derived from XSSFWorkbook class, this will extract the specific sheet from the workbook
		
		int totalRows = sheet.getLastRowNum();
		int totalCells = sheet.getRow(2).getLastCellNum();
		System.out.println("number of rows are "+totalRows);
		System.out.println("number of column are "+totalCells);
		
		for (int r=0;r<=totalRows;r++) 
		{
			XSSFRow currentRow = sheet.getRow(r);
//			System.out.println(" ");
			for (int c=0;c<totalCells;c++) 
			{
			XSSFCell cell = currentRow.getCell(c);
//			System.out.println(" ");
			System.out.print(cell.toString());
			
			}
			System.out.println();
		}
		
	}

}
 