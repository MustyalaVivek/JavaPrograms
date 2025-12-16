package Inheritance;
public class Problem2 {
	public static void main(String[] args) {
		Animal a=new Dog();
		System.out.println("Dog sounds: ");
		a.sound();
		Animal b=new Cat();
		System.out.println("Cat sounds: ");
		b.sound();
		Animal c=new Cow();
		System.out.println("Cow sounds: ");
		c.sound();

	}

}
