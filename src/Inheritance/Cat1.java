package Inheritance;

public class Cat1 implements Animal1{

	@Override
	public void makeSound() {
		System.out.println("Cat sounds MEOW MEOW!!!");
		
	}

	@Override
	public void eat() {
		System.out.println("Cat is eating food");
		
	}

}
