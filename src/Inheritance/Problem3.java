package Inheritance;
//Problem 3: Create an abstract class Appliance with fields for brand and power consumption,
//and an abstract method void turnOn(). Create three subclasses, WashingMachine, Refrigerator, and Microwave,
//each providing their own implementation of the turnOn method. 
//Write a main method to create instances of WashingMachine, Refrigerator, and Microwave, 
//and invoke the turnOn method on each instance to display brand and power consumed.

public class Problem3 {
 public static void main(String[] args) {
	 System.out.println("Washing Machine Details:");
	Appliance a=new WashingMachine("IFB",250);
	a.turnOn();
	 System.out.println("Refridgerator Details:");
	Appliance b=new Refrigerator("Samsung",500);
	b.turnOn();
	System.out.println("Microwave Details: ");
	Appliance c=new Microwave("LG",750);
	c.turnOn();
}
}
