package com.company;
import com.company.account.Account;
import com.company.hr.Employee;
public class CompanyTest {
	public static void main(String[] args) {
		System.out.println("Account Details: ");
		Account a=new Account(123, "Savings", "Mancherial");
		a.displayAccountDetails();
		System.out.println("**************************************************************");
		System.out.println("Employee Details: ");
		Employee b=new Employee(60,"Vivek","Tester",10000);
		b.displayEmployeeDetails();
		
	}
}
