package com.company.hr;

public class Employee {
	private int empid;
	private String empname;
	private String empDesignation;
	private double empSalary;
	public Employee(int empid, String empname, String empDesignation, double empSalary) {
		this.empid = empid;
		this.empname = empname;
		this.empDesignation = empDesignation;
		this.empSalary = empSalary;
	}
	public void displayEmployeeDetails() {
		System.out.println("ID:"+empid+"\n"+"Emp name:"+empname+"\n"+"Designation:"+empDesignation+"\n"+"Salary:"+empSalary);
	}

	}
	

