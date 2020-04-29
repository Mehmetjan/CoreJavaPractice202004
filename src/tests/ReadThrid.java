package tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadThrid {

	public static void main(String[] args) throws IOException {
		 Properties prop = new Properties();
		 FileInputStream fil3 = new FileInputStream("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\ThridFile.properties");
          prop.load(fil3);
          System.out.println(prop.getProperty("score"));
         System.out.println(System.getProperty("user.dir"));
         
         }
	
}


