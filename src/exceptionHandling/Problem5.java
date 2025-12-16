package exceptionHandling;
import java.util.Scanner;
public class Problem5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=0;
		int b=0;
		try {
			System.out.println("Enter two no's:");
			a=sc.nextInt();
			b=sc.nextInt();
			try {
				int c=a/b;
				System.out.println(c);
			}
			catch(ArithmeticException e) {
				System.out.println(e.getMessage());
			}
			try {
				int arr[]=new int[5];
				for(int i=0;i<=arr.length;i++) {
					arr[i]=i;
				}
			}
			catch(ArrayIndexOutOfBoundsException e) {
				System.out.println(e.getMessage());
			}
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Operation is completed");
		}
		sc.close();
	}
}
