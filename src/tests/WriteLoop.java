package tests;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteLoop {

	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\Mehme\\eclipse-workspace\\SeleniumPractice\\FileHandling\\src\\files\\for.txt");
       FileWriter wf  = new FileWriter(f,false);
       BufferedWriter bw = new BufferedWriter(wf);
       for(int i=0; i<5;i++) {
    	   for(int j=0;j<5;j++) {
    		   int num = (int)(Math.random()*10);
    		   bw.write(j+"\t");
    	   }
    	   bw.newLine();  	   
       }
       
       bw.close();
		
	}

}
