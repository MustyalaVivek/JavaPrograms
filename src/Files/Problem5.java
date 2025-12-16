package Files;

import java.io.*;
public class Problem5 { 
public static void main(String[] args) throws IOException { 
	File f = new File("D:/Files/encrypted.txt"); 
	BufferedWriter bw = new BufferedWriter(new FileWriter(f)); 
	String input = "My name is Vivek My lab coordinators "
			+ "are Soumya Mam and Vineela Mam"; 
	// System.out.println((char)(input.charAt(0)+3)); 
	for (int i = 0; i < input.length(); i++) { 
		if (input.charAt(i) == ' ') 
			bw.write(' '); 
		else { 
			bw.write((char) (input.charAt(i) + 3)); 
		} 
	} 
	bw.close(); 
	FileReader fr = new FileReader( "D:/Files/encrypted.txt"); 
	BufferedReader br = new BufferedReader(fr); 
	File f2 = new File("D:/Files/decrypted.txt"); 
	BufferedWriter bw2 = new BufferedWriter(new FileWriter(f2)); 
	String line=br.readLine(); 
//System.out.println(line); 
	for (int i = 0; i<line.length() ; i++) { 
		if (line.charAt(i) == ' ') 
			bw2.write(' '); 
		else { 
			//System.out.println((char)input.charAt(i)); 
			bw2.write((char)line.charAt(i)-3); 
		} 
	} 
	br.close(); 
	bw2.close(); 
	System.out.println("Encoding and decoding done"); 
	} 
}
