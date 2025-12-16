package Examples;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
public class LongestWord {
	public static void main(String[] args) throws Exception{
		File f=new File("D:/Files/Length.txt");
		FileWriter fw=new FileWriter("D:/Files/Length.txt");
		fw.write("Technology is evolving rapidly, changing the way we live, work, and communicate every day ");
		fw.write(" From artificial intelligence to renewable energy, innovation is shaping a smarter and more sustainable future.");
		fw.close();
		FileReader fr=new FileReader("D:/Files/Length.txt");
		BufferedReader br=new BufferedReader(fr);
		String line;
		String longestWord=" ";
		while((line=br.readLine())!=null) {
			String words[]=line.split("\\s++");
			for(String s:words) {
				if(s.length()>longestWord.length()) {
					longestWord=s;
				}
			}
		}
		br.close();
		System.out.println("Longest Word: "+longestWord);
		System.out.println("Length: "+longestWord.length());
		
		
	}
}
