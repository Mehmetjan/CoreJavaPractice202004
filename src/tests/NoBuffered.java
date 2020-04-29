package tests;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class NoBuffered {

	public static void main(String[] args) throws IOException {
		File newFile = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\textFile.txt");
		FileWriter fw = new FileWriter(newFile);
		fw.write("this is file written without buffered dreader");
		fw.close();
		

	}

}
