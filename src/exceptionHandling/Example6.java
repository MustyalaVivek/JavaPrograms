package exceptionHandling;
import java.util.Scanner;
class Customer4{
	private Account1 accHoldername;
	private String address;
	private int id;
	private String phonenumber;
	public Customer4(Account1 accHoldername, String address, int id, String phonenumber) {
		this.accHoldername = accHoldername;
		this.address = address;
		this.id = id;
		this.phonenumber = phonenumber;
	}
	public void disp() {
		System.out.println( "Address:"+address+"\n"+"ID:"+id+"\n"+"Phno:"+phonenumber);
		accHoldername.disp2();
	}	
}
class Account1{
	private int accno;
	private String accType;
	private String name;
	private  int balance;
	public Account1(int accno, String accType,int balance,String name) {
		this.accno = accno;
		this.accType = accType;
		this.name=name;
		this.balance=balance;
	}
	public void disp2() {
		System.out.println("Account no:"+accno+"\n"+"Account Type:"+accType+"\n"+"Name:"+name+"\n"+"Balance:"+balance);
	}
	public void SimpleIntrest() throws NegativeBalanceException{
		try{
			if(balance<0) {
			throw new NegativeBalanceException("Balance cannot be negative!");
		}
		double si=(balance*5*3)/100;
		System.out.println("The simple intrest is:"+si);
		}
		catch(NegativeBalanceException nb) {
			System.err.println(nb);
			System.out.println("Exception is caught");
		}
	}
}



public class Example6 {
	public static void main(String[] args) {
		System.out.println("Account Details: ");
		System.out.println("****************");
		Account1 a=new Account1(123,"Savings",-2200,"Vivek");
		try {
		a.SimpleIntrest();
		}
		catch(NegativeBalanceException e){
			//System.err.println(e);
			System.out.println(e.getMessage());
		}
		System.out.println("*********************************************************************************************");
		System.out.println("Customer Details: ");
		System.out.println("*****************");
		Customer4 c=new Customer4(a,"Mancherial",120,"9686623235");
		c.disp();
	}
}

