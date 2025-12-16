package Files;
import java.io.*;
//2. Write a program to read the same program file and write it to other file with 
//the lines number added before each line, starting from 1.

public class Problem2 {
	public static void main(String[] args) throws Exception{
		File f=new File("D:/Files/Result4.txt");
		System.out.println("File is created");
		FileReader fr=new FileReader("D:/myWorkspace/JavaProject1/src/Files/Problem2.java");
		BufferedReader br=new BufferedReader(fr);
		BufferedWriter bw=new BufferedWriter(new FileWriter(f));
		int count=1;
		int x;
		String line;
		
			
			while((line=br.readLine())!=null) {
			bw.write(count+" "+line+"\n");
			line=br.readLine();
			count++;
		}
			System.out.println("File written with numbers");
			br.close();
			bw.close();
		}
		
	}

