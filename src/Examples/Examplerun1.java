package Examples;

import java.util.*;
//1: Create and Traverse a List of User-Defined Objects 
//Write a Java program to create a list of Student objects, add 5 students to it, and traverse the list to print each 
//student's details (id, name, grade). 
//Student s=new Student();
//syso(s)
class Student{
	int rollno;
	String name;
	String dept;
	double gpa;
	public Student(int rollno, String name, String dept, double gpa) {
		this.rollno = rollno;
		this.name = name;
		this.dept = dept;
		this.gpa = gpa;
	}
	public int getRollno() {
		return rollno;
	}
	public String getName() {
		return name;
	}
	public String getDept () {
		return dept;
	}
	public double getGpa() {
		return gpa;
	}
	@Override
	public String toString() {
		return "Student["+ rollno+"   "+name+"   "+dept+"   "+gpa+"]";
	}
	
}
public class Examplerun1{
	public static void main(String[] args) {
		List<Student> li = new ArrayList<Student>();
		li.add(new Student(1,"Nani","CS",9.4));
		li.add(new Student(2,"VDK","IT",8.4));
		li.add(new Student(3,"RT","Mech",8.2));
		li.add(new Student(4,"PK","IT",7.4));
		li.add(new Student(5,"RC","CS",8.7));
		li.add(new Student(6,"NTR","IT",9.4));
		li.add(new Student(7,"AA","CS",8.8));
		//Sort based on the ascending order of the name
		Collections.sort(li, new Comparator<Student>() {
			@Override
			public int compare(Student s1, Student s2) {
				return s1.getName().compareTo(s2.getName());
			}
		}); 
		li.forEach(System.out::println);
		System.out.println("According to the length");
		//Sort based on the length of the name
		Collections.sort(li,new MyComparator());
//		li.forEach(System.out::println);
		for(Student s:li) {
			System.out.println(s);
		}
		//According to the id
		
		//Collections.sort(li,(s1,s2)->s2.getRollno().compareTo(s1.getRollno()));
		
//		double sum=0;
//		int cscount = 0;
//		for(Student s:li) {
//			if(s.getDept().equals("CS")) {
//				sum=sum+s.getGpa();
//				cscount++;
//				System.out.println(s);
//			}
//		}
//		float avg = (float) (sum/cscount);
//		System.out.println(avg);
		//Collections.sort();;
	
	}
	 
}
class MyComparator implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		return o1.getName().length()-o2.getName().length();
	}
}
//	
//	
//}

