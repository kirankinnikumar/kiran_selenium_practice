package day40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

public class WritingDataInExcel {
	
	public static void main(String[]args) throws IOException {
		FileOutputStream file =new FileOutputStream("/Users/KiranKumar/eclipse-workspace/kiran_selenium_webdriver/Testdata/myfile.xlsx");
		
		SXSSFWorkbook workbook = new SXSSFWorkbook();
		
		SXSSFSheet sheet=workbook.createSheet("Data");
		
		SXSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("Welcome");
		row1.createCell(1).setCellValue("1996");
		row1.createCell(2).setCellValue("Automation");
		
		SXSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("Helow World");
		row2.createCell(1).setCellValue("2000");
		row2.createCell(2).setCellValue("Automatic");
		
		SXSSFRow row3 = sheet.createRow(2);
		row3.createCell(0).setCellValue("creating data");
		row3.createCell(1).setCellValue("2025");
		row3.createCell(2).setCellValue("testing");
		
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("file is created");
		
	}

}
