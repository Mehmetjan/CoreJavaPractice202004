package tests;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;


public class ReadFiles {

	public static void main(String[] args) throws IOException {
		
		Properties read = new Properties();
		FileInputStream  fis = new FileInputStream("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\FirstFile.properties");
	      read.load(fis);
	   System.out.println(read.getProperty("age"));
	}


}
