package tests;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Reader {
	
public static void main(String[] args) throws IOException {
	
	File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\codes.txt");
	FileReader fr = new FileReader(f);
	BufferedReader br = new BufferedReader(fr);
	System.out.print ( br.readLine());
	String line = null;
	while(( line =br.readLine())!=null) {
		System.out.println(line);
		
	}
	
	
	br.close();
	
	
}


}
