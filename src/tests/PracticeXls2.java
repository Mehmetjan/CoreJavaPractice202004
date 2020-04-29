package tests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PracticeXls2 {

	public static void main(String[] args) throws IOException {
	
		try {
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet1 = workbook.createSheet("sheet1");
		XSSFSheet sheet2 = workbook.createSheet("sheet2");
		
		Row row0 = sheet1.createRow(0);
		Row row1 = sheet1.createRow(1);
		Row row2 = sheet1.createRow(2);

		Row row20 = sheet2.createRow(0);
		Row row21 = sheet2.createRow(1);
		Row row22 = sheet2.createRow(2);
		
		Cell cellA1 = row0.createCell(0);
		Cell cellB1 = row0.createCell(1);
		Cell cellA2 = row1.createCell(0);
		Cell cellB2 = row1.createCell(1);
		Cell cellA3 = row2.createCell(0);
		Cell cellB3 = row2.createCell(1);
		
		Cell cellAA0 = row20.createCell(0);
		
		cellA1.setCellValue("name");
		cellB1.setCellValue("jack");
		cellA2.setCellValue("gender");
		cellB2.setCellValue("male");
		cellA3.setCellValue("school");
		cellB3.setCellValue("harvard");
		
		
		cellAA0.setCellValue("new sheet");
		
		
		File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\\\practice2.xlsx");
		FileOutputStream fo = new FileOutputStream(f);
		workbook.write(fo);
		fo.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("file is created, check the both sheet.");
	}

}
