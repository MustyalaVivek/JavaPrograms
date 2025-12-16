package Inheritance;

public class Main4 {
	public static void main(String[] args) {
		Animal1 a=new Dog1();
		a.eat();
		a.makeSound();
		Animal1 b=new Cat1();
		b.eat();
		b.makeSound();
	}
}
