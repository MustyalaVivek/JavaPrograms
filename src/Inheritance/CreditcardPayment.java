package Inheritance;
public class CreditcardPayment implements Payment{
	private int money;
	@Override
	public void pay(int money) {
		this.money=money;
		System.out.println("Payment of "+money+" was done through Credit Card");
		
	}
}
