package Files;

import java.io.*;

// 4.Write a Java program to find the longest word in a text file
public class Problem4 {
	public static void main(String[] args) throws Exception {
		File f=new File("D:/Files/Solution4.txt");
		FileWriter fw=new FileWriter("D:/Files/Solution4.txt");
		fw.write("File is created \n File written with numbers");
		fw.close();
		FileReader fr=new FileReader("D:/Files/Solution4.txt");
		BufferedReader br=new BufferedReader(fr);
		String maxword="";
		String line;
		while((line=br.readLine())!=null) {
			String word="";
			for(int i=0;i<line.length();i++) {
				char ch=line.charAt(i);
				if((ch>='A'&& ch<='Z')||( ch>='a'&& ch<='z')) {
					word+=ch;
				}
				else {
					if(word.length()>maxword.length()) {
						maxword=word;
					}
					word="";
				}
			}
			if (word.length() > maxword.length()) {
                maxword= word;
		}
	}
		  br.close();
	        System.out.println("Longest word: " +maxword);
	        System.out.println("Length: " +maxword.length());
}
}
