package tests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Sheet1 {

	public static void main(String[] args) throws IOException {
	try {
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet1 = workbook.createSheet("sheet11");
		XSSFSheet sheet2 = workbook.createSheet("Sheet22");
		Row row0 = sheet1.createRow(0);
		Row row1 = sheet1.createRow(1);
		Row row2 = sheet2.createRow(2);
		
		Cell  cellA = row0.createCell(0);
		Cell   cellB = row0.createCell(1);
		Cell cellC =row1.createCell(0);
		Cell  cellD = row1.createCell(1);
		Cell cellE = row1.createCell(2);
		
		cellA.setCellValue("name");
		cellB.setCellValue("mehemt");
		cellC.setCellValue("gender");
		cellD.setCellValue("male");
		cellE.setCellValue("total");
		
		File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\practice.xlsx");
		FileOutputStream fo = new FileOutputStream(f);
		workbook.write(fo);
		fo.close();
	}
	catch(Exception e) {
		System.out.println(e);
	}
  System.out.println("file is created");
		
		
		
	}

}
