package tests;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class DemoExcel {

	public static void main(String[] args) throws IOException {
	try {
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("firstSheet");
		Row row0  = sheet.createRow(0);
		Row row1 = sheet.createRow(1);
		
		Cell cellA = row0.createCell(0);
		Cell cellB = row0.createCell(1);
		cellA.setCellValue("name");
		cellB.setCellValue("mehmet");
		cellA=row1.createCell(0);
		cellB=row1.createCell(1);
		cellA.setCellValue("name");
		cellB.setCellValue("mehmetjan");
		
		
		
		File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\demo1.xlsx");
		FileOutputStream fo  = new FileOutputStream(f);
		workbook.write(fo);
		fo.close();
	}
	catch(Exception e) {
		System.out.println(e);
	}
		System.out.println("file is created");
		
	}

}
