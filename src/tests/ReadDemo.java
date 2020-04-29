package tests;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadDemo {

	public static void main(String[] args) throws IOException {
		Properties pro = new Properties();
		FileInputStream file2 = new FileInputStream("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\demo.properties");
		pro.load(file2);
		System.out.println(pro.getProperty("education"));
		

	}

}
