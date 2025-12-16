package exceptionHandling;
public class Problem2 {
	public static void main(String[] args) {
		try {
			int arr[]=new int[5];
			System.out.println(arr[6]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace(); //to get all the details description, stack trace,object
			System.err.println(e); //to get the object as well as description
			System.out.println(e.getMessage());//to get only the message
		}
		finally {
			System.out.println("The operation is complete");
		}
	}
}
