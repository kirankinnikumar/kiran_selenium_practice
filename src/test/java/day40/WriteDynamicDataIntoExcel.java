package day40;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.streaming.SXSSFCell;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

public class WriteDynamicDataIntoExcel {

	public static void main(String[] args) throws IOException {
	FileOutputStream file = new FileOutputStream("/Users/KiranKumar/eclipse-workspace/kiran_selenium_webdriver/Testdata/myfile_dynamicdata.xlsx");
	
	SXSSFWorkbook workbook = new SXSSFWorkbook();
	
	SXSSFSheet sheet = workbook.createSheet("Dynamic_data");
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("enter how many rows?");
	int NoOfRow = sc.nextInt();
	
	System.out.println("enter how many cells?");
	int NoOfCells = sc.nextInt();
	
	   for(int r=0;r<=NoOfRow;r++) 
	   {
		SXSSFRow currentRow = sheet.createRow(r);
		 for(int c=0;c<=NoOfCells;c++) 
		 {
			SXSSFCell cell = currentRow.createCell(c);
			cell.setCellValue(sc.next());
		 }
		
	   }
	   
	workbook.write(file);//attach workbook to the file
	workbook.close();
	file.close();
	
	System.out.println("File is created");

	}

}
