package Files;

import java.io.*;

public class Problem1 {
	public static void main(String[] args) throws Exception {
		File f=new File(" D:/Files/resultfinal");
		System.out.println("File created successfully");
		FileReader fr=new FileReader("D:/myWorkspace/JavaProject1/src/Files/Problem1.java");
		FileWriter fw=new FileWriter("D:/Files/resultfinal");
		int x;
		int charcount=0;
		int linecount=0;
		int wordcount=0;
		while((x=fr.read())!=-1) {
			charcount++;
		
			if(x==' ') {
				wordcount++;
			}
			
			if(x=='\n') {
				linecount++;
			}
		}
		fw.write("Character count:"+charcount+"\n");
		fw.write("word count:"+(wordcount+linecount)+"\n");
		fw.write("line count:"+linecount);
		System.out.println("File created and written successfully");
		fr.close();
		fw.close();
	}
}
