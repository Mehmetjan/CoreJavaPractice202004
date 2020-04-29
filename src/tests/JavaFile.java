package tests;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class JavaFile {

	public static void main(String[] args) throws IOException {
	File javaFile = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\Created.java");
	FileWriter fw = new FileWriter(javaFile);
	BufferedWriter  bw = new BufferedWriter(fw);
	bw.write("public class Created");
	bw.newLine();
	bw.write("public static void main(String[] args){");
	bw.newLine();
	bw.write("System.out.prinln  ..} ");
	bw.close();
		
	

	}

}
