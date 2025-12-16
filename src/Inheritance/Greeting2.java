package Inheritance;
public class Greeting2 {
	void generateGreeting() {
		Greeting g=new Greeting() {
			public void sayHello() {
				System.out.println("Hello Friends from anonymous inner class!!!");
			}
		};
		
	g.sayHello();	
	}
}
