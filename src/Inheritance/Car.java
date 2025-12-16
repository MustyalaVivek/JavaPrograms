package Inheritance;
public class Car implements Vehicle {
	@Override
	public void startEngine() {
		System.out.println("Car is started");
	}
}