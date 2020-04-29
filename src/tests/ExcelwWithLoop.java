package tests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelwWithLoop {

	public static void main(String[] args) throws IOException {
		
		try {
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet1 = workbook.createSheet("sheet1");
		
		
		for(int  rows=0; rows<10;rows++) {
			Row row = sheet1.createRow(rows);
			
		for(int colums=0;colums<10;colums++) {
			Cell cells =row.createCell(colums);
			cells.setCellValue((int)(Math.random()*10));
		}

	}
		
		File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\for.xlsx");
	    FileOutputStream fo = new FileOutputStream(f);
	    workbook.write(fo);
		} catch(Exception e) {
			System.out.println(e);
		}
	
	}
}
