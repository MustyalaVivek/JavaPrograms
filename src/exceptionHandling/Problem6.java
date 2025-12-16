package exceptionHandling;
import java.util.Scanner;
//Problem 1: Create Customer class with the relevant information like name, address, id, phone no etc. 
//Write a parameterized constructor and relevant methods (disp(), etc) appropriately.         
//Create Account class with account type, account number, minimum balance etc., 
//Write calculateInterest method (use simple interest – assume time and rate appropriately).
//Create a user defined exception class “NegativeBalanceException” and throw that exception when there is negative balance 
//while calculating the interest.
//Use Account class in Customer class display the details of customer with account information.
//(No Inheritance – use association only)
class Customer{
	Scanner sc=new Scanner(System.in);
	private Account accHoldername;
	private String address;
	private int id;
	private String phonenumber;
	public Customer( String address, int id, String phonenumber,Account accHoldername) {
		this.accHoldername = accHoldername;
		this.address = address;
		this.id = id;
		this.phonenumber = phonenumber;
	}
	@Override
	public String toString() {
		return accHoldername+"\n"+"Address:"+address+"\n"+"ID:"+id+"\n"+"Phno:"+phonenumber;
	}	
}
class Account{
	private int accno;
	private String accType;
	private String name;
	private  int balance;
	public Account(int accno, String accType,int balance,String name) {
		super();
		this.accno = accno;
		this.accType = accType;
		this.name=name;
		this.balance=balance;
	}
	public void SimpleIntrest() throws NegativeBalanceException{
		if(balance<0) {
			throw new NegativeBalanceException("Balance cannot be negative!");
		}
		double si=(balance*5*3)/100;
		System.out.println("The simple intrest is:"+si);
	}
	@Override
	public String toString() {
		return "Account no:"+accno+"\n"+"Account Type:"+accType+"\n"+"Name:"+name+"\n"+"Balance:"+balance;
	}
}


public class Problem6 {
	public static void main(String[] args) {
		System.out.println("Account Details: ");
		System.out.println("****************");  
		Account a=new Account(123,"Savings",-2200,"Vivek");
		System.out.println(a);
		try {
		a.SimpleIntrest();
		}
		catch(NegativeBalanceException e){
			//System.err.println(e);
			System.err.println(e);
		}
		System.out.println("*********************************************************************************************");
		System.out.println("Customer Details: ");
		System.out.println("*****************");
		Customer c=new Customer("Mancherial",120,"9686623235",a);
		System.out.println(c);
	}
}
