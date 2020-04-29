package tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ReadExcel {

	public static void main(String[] args) throws IOException {
	File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\demo1.xlsx");
    FileInputStream fi = new FileInputStream(f);
    Workbook workbook= WorkbookFactory.create(fi);
    org.apache.poi.ss.usermodel.Sheet sheet0 = workbook.getSheetAt(0);
    Row row0  = sheet0.getRow(0);
    Cell cell0=row0.getCell(0);
    System.out.println(cell0);
    
    
    
    
	}

}
