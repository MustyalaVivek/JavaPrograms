package Files;
import java.io.*;
public class Problem3 {
	public static void main(String[] args) throws Exception{
		File f=new File("D:/Files/Result4.txt");
		System.out.println("File is created");
		FileReader fr=new FileReader("D:/myWorkspace/JavaProject1/src/Files/Problem3.java");
		BufferedReader br=new BufferedReader(fr);
		BufferedWriter bw=new BufferedWriter(new FileWriter(f));
		int count=1;
		int x;
		String line;
			while((line=br.readLine())!=null) {
			bw.write(count+" "+line+"\n");
			count++;
			if(count==4) {
				break;
			}
		}
			System.out.println("File written with numbers");
			br.close();
			bw.close();
		}
		
	}

