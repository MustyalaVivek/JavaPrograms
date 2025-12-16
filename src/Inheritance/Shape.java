package Inheritance;
abstract public class Shape {
	abstract double area();
}
 class Rectangle extends Shape{
	 double length;
	 double bredth;
	 
	public Rectangle(double length, double bredth) {
		this.length = length;
		this.bredth = bredth;
	}

	@Override
	double area() {
 		return length * bredth;
	}
 }
	class Circle extends Shape{
		double r;
		Circle(int r){
			this.r=r;
		}
		@Override
		double area() {
			return 3.14*r*r;
		}
		
	}
	
 
