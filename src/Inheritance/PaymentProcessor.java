package Inheritance;

public class PaymentProcessor {
	private Payment p;
	PaymentProcessor(Payment p){
		this.p=p;
	}
	public void processPayment(int money) {
		p.pay(money);
	}
}
   