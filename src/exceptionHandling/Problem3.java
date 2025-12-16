package exceptionHandling;
public class Problem3 {
	public static void main(String[] args) {
		try {
			String s=null;
			System.out.println("The length of the string is: "+s.length());
		}
		catch(Exception e) {
			e.printStackTrace();
			System.err.println(e);
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("The operation is completed!!!");
		}
	}
}
