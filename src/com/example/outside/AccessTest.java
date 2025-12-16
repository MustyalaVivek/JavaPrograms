package com.example.outside;
import com.example.access.class1;
//import com.example.access.class2;//package private class is not accessible
public class AccessTest {
	public static void main(String[] args) {
		class1 c=new class1();
		c.showpublicMessage();
		//class2 c1=new class2();
		//c1.showPackageprivateMessage();
		System.out.println("Private package class cant be accessed");
	}
}
