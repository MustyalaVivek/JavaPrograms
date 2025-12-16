package Files;
import java.io.*;
public class fileDemo {
	public static void main(String[] args) throws IOException {
		File f1=new File("C:/Users/HP/OneDrive/Desktop/Files/First.txt");
		FileWriter fw=new FileWriter(f1);
		fw.write("Java is oop language \n Java is Robust");
		fw.write("Java is secure \n Java is platform independent \n");
		fw.write("Java is simple");
		System.out.println("File written Successfully!!!!");
		fw.close();
	}
}
