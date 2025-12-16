package exceptionHandling;
import java.util.*;
public class Problem1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two no's: ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		try {
			int c=a/b;
			System.out.println("The result is: "+c);
		}
		catch(ArithmeticException e) {
			System.err.println(e);
		}
		finally {
			System.out.println("Operation is complete");
		}
		sc.close();
		
	}
}
