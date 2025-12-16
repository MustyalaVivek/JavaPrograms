package Examples;
import java.io.*;
import java.util.LinkedHashSet;
public class Uniquewords {
	public static void main(String[] args) throws Exception {
		FileReader fr=new FileReader("D:/Files/Result7.txt");
		BufferedReader br=new BufferedReader(fr);
		LinkedHashSet<String> file=new LinkedHashSet<>();
		String line;
		while((line=br.readLine())!=null) {
			String words[]=line.split("\\s++");
			for(String word:words) {
				if(!word.isEmpty()) {
					file.add(word);
				}
			}
		}
		System.out.println("UNIQUE WORDS");
		for(String word:file) {
			System.out.println(word);
		}
		br.close();
		
	}
	
}
