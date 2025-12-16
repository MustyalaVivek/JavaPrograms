package Examples;
import java.io.*;
import java.util.*;
public class Duplicates {
	public static void main(String[] args) throws Exception {
		FileReader fr=new FileReader("D:/Files/Result7.txt");
		BufferedReader br=new BufferedReader(fr);
		HashMap<String,Integer> dup=new HashMap<>();
		String line;
		while((line=br.readLine())!=null) {
			String[] words=line.split("\\s++");
			for(String word:words) {
				if(!word.isEmpty()) {
					if(dup.containsKey(word)) {
						dup.put(word,dup.get(word)+1);
					}
					else {
						dup.put(word,1);
					}
				}
			}
			
		}
        System.out.println("Duplicate words in the file:");
        for (String word : dup.keySet()) {
            if (dup.get(word) > 1) {
                System.out.println(word + " : " + dup.get(word));
		}
		}
        br.close();
	}
	
}
