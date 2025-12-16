package LabExam;
class Customer{
	private int cid;
	private String name;
	private String account;
	private String address;
	public Customer(int cid, String name, String account, String address) {
		super();
		this.cid = cid;
		this.name = name;
		this.account = account;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Id:"+cid+"\n"+"Name:"+name+"\n"+"Account:"+account+"\n"+"Address:"+address;
	}
	
}
class Account{
	private Customer customername;
	private int accno;
	private int balance;
	public Account(Customer customername, int accno, int balance) {
		super();
		this.customername = customername;
		this.accno = accno;
		this.balance = balance;
	}
	public void withdraw(int money) throws Exception{
		try {
			if(balance<money) {
				throw new InsufficientBalance("Insufficient Funds!!!!");
			}
			else {
				balance=balance+money;
			}
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
	public void deposit(int money) {
		balance =balance+money;
		System.out.println("Updated Balance:"+balance);
	}
	public void getBalance() throws Exception {
		try {
			if(balance<0) {
				throw new NegativeBalance("Negative Balance");
			}
			else {
				System.out.println(balance);
			}
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
		
	}
	@Override
	public String toString() {
		return "Customer name:"+customername+"\n"+"Account number:"+accno+"\n"+"Balance:"+balance;
	}
	
}
class Address{
	private Customer address;
	private String street;
	private String city;
	private String State;
	private String pincode;
	public Address(Customer address, String street, String city, String state, String pincode) {
		super();
		this.address = address;
		this.street = street;
		this.city = city;
		State = state;
		this.pincode = pincode;
	}
	public String toString() {
		return "Customeraddress:"+address+"\n"+"Street:"+street+"\n"+"City:"+city+"\n"+"State:"+State+"\n"+"Pincode:"+pincode;
	}
	
}
public class Problem4 {
	public static void main(String[] args) throws Exception{
		Customer c=new Customer(123,"Vivek","SBI","Rangareddy");
		Account a=new Account(c, 5884, 20000);
		System.out.println("Bank Deatils associated with customer:");
		System.out.println();
		System.out.println(a);
		a.withdraw(30000);
		Address add=new Address(c, "SR Nagar", "Hyderabad", "Telangana", "504208");
		System.out.println();
		System.out.println("Address Deatils associated with the Customer:");
		System.out.println();
		System.out.println(add);
		System.out.println();
		System.out.println("Showing the negative Balance Exception:");
		System.out.println();
		Account a1=new Account(c,9876,-1452);
		a1.getBalance();
		System.out.println(a1);
		
	}
}
