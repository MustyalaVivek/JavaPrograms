package exceptionHandling;
import java.util.*;
public class Problem4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String str =sc.nextLine();
		try {
			//s=Integer.parseInt(s);
			  int a=Integer.parseInt(str);
			  System.out.println(a);
		}
		catch(Exception e){
			System.err.println(e);
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Operation is completed");
		}
		sc.close();
		
	}
	}
	
