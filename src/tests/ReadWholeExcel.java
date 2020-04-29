package tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadWholeExcel {

	public static void main(String[] args) throws IOException {
		File f= new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\for.xlsx");
        FileInputStream fi = new FileInputStream(f);
        Workbook workbook = WorkbookFactory.create(fi);
        Sheet sheet0 = workbook.getSheetAt(0);
        
        for(Row row: sheet0) {
        	for(Cell cell: row) {
        		switch(cell.getCellType ()) {
        		case STRING:
        			System.out.print(cell.getStringCellValue()+"\t");
        			break;
        		case BLANK:
        		System.out.print("blank"+"\t");
        		break;
        		case NUMERIC:
        			System.out.print(cell.getNumericCellValue()+"\t");
        		}
        		
        	}
        	
        	System.out.println();
        }
	
	}

}
