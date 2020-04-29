package tests;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CreateFileTxt {

	public static void main(String[] args) throws IOException  {
		File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\testTxt.txt");
	      f.createNewFile();
	   FileWriter fw = new FileWriter("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\testTxt.txt");
	   BufferedWriter bw = new BufferedWriter(fw);
	   bw.write("i have generated a txt file and wrote this inside the file");
	   bw.newLine();
	   bw.write("this is second line");
	   bw.flush();
	   
	   // read the file again
	   
	   FileReader fr = new FileReader(f);
	   BufferedReader br  = new BufferedReader(fr);
//	   System.out.println(br.readLine());
//	   System.out.println(br.readLine());
	   String i;
	   
	   while((i = br.readLine())!=null) {
		   System.out.println(i);
		   
	   }
	     
	
	}

}
