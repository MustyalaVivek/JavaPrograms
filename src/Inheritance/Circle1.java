package Inheritance;

public class Circle1 implements Shape1,Colorful {

	@Override
	public void fillColor() {
		System.out.println("Color is filled");
		
	}

	@Override
	public void draw() {
		System.out.println("Completed drawing");
		
	}

	@Override
	public void calculateArea() {
		System.out.println("Area is calculated");
		
	}

}
