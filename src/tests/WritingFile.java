package tests;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WritingFile {
public static void main(String[] args) throws IOException {
	File myFile = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\javaCreatedFile.txt");
	FileWriter fw = new FileWriter(myFile);
	BufferedWriter bWriter = new BufferedWriter(fw);
	bWriter.write("this is frist line I have writted on this java created file");
	bWriter.newLine();
	bWriter.write("this is second line");
	bWriter.close();
	
	
	
}
	

	}

 
