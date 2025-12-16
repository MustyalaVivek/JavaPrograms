package Examples;
import java.io.*;
public class Files {
	public static void main(String[] args) throws Exception {
		File f=new File("D:/Files/Resultrun.txt");
		System.out.println("File Created Succesfully!!!");
		FileReader fr=new FileReader("D:/myWorkspace/JavaProject1/src/Examples/Files.java");
		BufferedReader br=new BufferedReader(fr);
		BufferedWriter bw=new BufferedWriter(new FileWriter(f));
		int count=1;
		String line;
		while((line=br.readLine())!=null) {
			bw.write(count+" "+line);
			bw.newLine();
			count++;
		}
		System.out.println("File written with numbers!!!");
		br.close();
		bw.close();
	}
	}

