package Inheritance;

public class Problem1 {
    	public static void main(String[] args) {
    		System.out.println("Rectangle details:");
			Shape s1=new Rectangle(5,4);
			System.out.println("The area of rectangle: "+s1.area());
			System.out.println("Circle details: ");
			Shape s2=new Circle(5);
			System.out.println("The area of circle is: "+s2.area());
		}
}
