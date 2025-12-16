package com.example.test;
import com.example.math.Calculator;
public class Mathtest {
	public static void main(String[] args) {
		int i=20;
		int j=5;
		Calculator c=new Calculator();
		int sumresult=c.add(i,j);
		System.out.println("The sum of the given numbers is:"+sumresult);
		int diff=c.sub(i,j);
		System.out.println("The difference of given two numbes is: "+diff);
		int multi=c.mul(i,j);
		System.out.println("The multiplication of given two numbes is: "+multi);
		int division=c.div(i,j);
		System.out.println("The division of given two numbes is: "+division);
	}
	
	
	
}
