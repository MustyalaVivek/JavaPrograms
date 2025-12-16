package com.company.account;
public class Account {
	private int accno;
	private String accType;
	private String branch;
	static private String Bankname="SBI";
	public Account(int accno,String accType,String branch){
		this.accno=accno;
		this.accType=accType;
		this.branch=branch;
	}
	public void displayAccountDetails() {
		System.out.println("Account number:"+accno+"\n"+"Account type:"+accType+"\n"+"Branch:"+branch+"\n"+"Bankname:"+Bankname);
	}
	
}
