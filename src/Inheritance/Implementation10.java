package Inheritance;
public class Implementation10 {
	public void createPrinter() {
		Printer p=new Printer() {
			@Override
			public void printMessage() {
				System.out.println("This is the message from Implementation class ");
			}
		};
		p.printMessage();
	}
	
}
