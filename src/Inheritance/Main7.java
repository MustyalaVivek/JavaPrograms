package Inheritance;

public class Main7 {
 public static void main(String[] args) {
	 Payment cc=new CreditcardPayment();
	 Payment pp=new PaypalPayment();
	 
	 PaymentProcessor p1=new PaymentProcessor(cc);
	 PaymentProcessor p2=new PaymentProcessor(pp);
	 System.out.println("Credit card payment details: ");
	 p1.processPayment(5000);
	 System.out.println("**************************");
	 System.out.println("Paypal Payment details: ");
	 p2.processPayment(15000);
}
}
