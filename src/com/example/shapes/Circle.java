package com.example.shapes;
import com.example.utils.*;
public class Circle {
	public static void main(String[] args) {
		MathUtils m=new MathUtils();
		int r=5;
		double area=m.piValue()*r*r;
		System.out.println("The area of the circle is: "+area);
	}
	}

