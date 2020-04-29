package tests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PracticeSheet {

	public static void main(String[] args) throws IOException {
	
		try {
		
		XSSFWorkbook workbook  = new XSSFWorkbook();
		XSSFSheet sheet1 = workbook.createSheet("sheet11");
		XSSFSheet sheet2 = workbook.createSheet("sheet22");
		XSSFSheet sheet3 = workbook.createSheet("sheet33");
		
		Row row0 = sheet1.createRow(0);
		Row row1 = sheet1.createRow(1);
		Row row2 = sheet1.createRow(2);
		Row row3 = sheet1.createRow(3);
		Row row4 = sheet1.createRow(4);
		Row row5 = sheet1.createRow(5);
		
		Cell cellA1 = row0.createCell(0);
		Cell cellB1 = row0.createCell(1);
		Cell cellA2 = row1.createCell(0);
		Cell cellB2 = row1.createCell(1);
		Cell cellA3 = row2.createCell(0);
		Cell cellB3 = row2.createCell(1);
		Cell cellA4 = row3.createCell(0);
		Cell cellB4 = row3.createCell(1);
		Cell cellA5 = row4.createCell(0);
		Cell cellB5 = row4.createCell(1);
		Cell cellA6 = row5.createCell(0);
		Cell cellB6 = row5.createCell(1);
		
		cellA1.setCellValue("name");
		cellB1.setCellValue("Mehmet");
		cellA2.setCellValue("gender");
		cellB2.setCellValue("male");
		cellA3.setCellValue("education");
		cellB3.setCellValue("graduate");
		cellA4.setCellValue("city");
		cellB4.setCellValue("Fairfax");
		cellA5.setCellValue("age");
		cellB5.setCellValue(32);
		cellA6.setCellValue("occupation");
		cellB6.setCellValue("QA");
		
		
		File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\list.xlsx");
        FileOutputStream fo = new FileOutputStream(f);
        workbook.write(fo);
        fo.close();
		} catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("file is created, go and check it");
        
        
        		
		 

	}

}
