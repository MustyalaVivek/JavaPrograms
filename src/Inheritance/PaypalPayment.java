package Inheritance;

public class PaypalPayment implements Payment {
	private int money;
	@Override
	public void pay(int money) {
		this.money=money;
		System.out.println("Payment of "+money+" was done through Paypal");
		
	}
	

}
