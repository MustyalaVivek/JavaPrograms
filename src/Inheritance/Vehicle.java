package Inheritance;
public interface  Vehicle {
	default void startEngine() {
		System.out.println("Engine started");
	}
}
