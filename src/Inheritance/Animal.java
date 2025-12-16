package Inheritance;
//Problem 2: Create an abstract class Animal with an abstract method void sound(). 
//Then, create three subclasses, Dog, Cat, and Cow, each implementing the sound method with their respective sounds.
//Write a main method to create instances of Dog, Cat, and Cow, and invoke the sound method on each instance.
public abstract class Animal {
	public abstract void sound();
}
class Dog extends Animal{

	@Override
	public void sound() {
		System.out.println("BOW BOW!!");
		
	}
}
class Cat extends Animal{

	@Override
	public void sound() {
		System.out.println("Meow Meow!!!");
		
	}
}
class Cow extends Animal{

	@Override
	public void sound() {
		System.out.println("Amba!!!");
		
	}
	
}

