package Files;
//Write a program to find the duplicates in the file
import java.io.*;
public class Problem7 {
	public static void main(String[] args) throws Exception {
		FileReader fr=new FileReader("D:/Files/Result7.txt");
		BufferedReader br=new BufferedReader(fr);
		String word[]=new String[1000];
		String line=br.readLine();
		int index=0;
		while((line=br.readLine())!=null) {
			String parts[]=line.trim().split("\\s+");
			for(int i=0;i<parts.length;i++) {
				word[index++]=parts[i];
			}
		}
		for(int i=0;i<index;i++) {
			if(word[i]==null) continue;
			for(int j=i+1;j<index;j++) {
				if(word[j]!=null&&word[i].equals(word[j])) {
					System.out.println("The repeated word is:"+word[j]);
					word[j]=null;
				}
			}
		}
		br.close();
		fr.close();
		
	}
	
}
