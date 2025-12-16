package Inheritance;

class Employee {
	private String empname;
	private int id;
	private int salary;
	public Employee(int id,String empname, int salary) {
		this.empname = empname;
		this.id = id;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return id+" "+empname+" "+salary;
	}
}
class Student{
	private Employee studentname;
	private String year;
	private String address;
	public Student(Employee studentname, String year, String address) {
		super();
		this.studentname = studentname;
		this.year = year;
		this.address = address;
	}
	@Override
	public String toString() {
		return studentname+" "+year+" "+address;
	}
	
}
class Address{
	private Student address;
	private String district;
	private String state;
	public Address(Student address,String district, String state) {
		super();
		this.address = address;
		this.district = district;
		this.state = state;
	}
	@Override
	public String toString() {
		return address+" "+district+" "+state;
	}
}
public class Composition{
	public static void main(String[] args) {
		Employee e=new Employee(123,"Vivek",100000);
		System.out.println(e);
		Student s=new Student(e,"2019","Hyderabad");
		System.out.println(s);
		Address a=new Address(s,"Rangareddy","Telangana");
		System.out.println(a);
	}
}



