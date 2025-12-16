package Examples;
import java.util.*;
//2: Find the Student with the Highest Grade 
//Write a Java program to find the student with the highest grade in a list of Student objects 
class Student1{
	private int rollno;
	private String name;
	private String branch;
	private double gpa;
	public Student1(int rollno, String name, String branch, double gpa) {
		this.rollno = rollno;
		this.name = name;
		this.branch = branch;
		this.gpa = gpa;
	}
	public int getRollno() {
		return rollno;
	}
	public String getName() {
		return name;
	}
	public String getBranch() {
		return branch;
	}
	public double getGpa() {
		return gpa;
	}
	@Override
	public String toString() {
		return "Student1["+rollno+" "+name+" "+branch+" "+gpa+"]";

	}
}

class Mycomparator implements Comparator<Student1>{

	@Override
	public int compare(Student1 o1, Student1 o2) {
		return o1.getName().compareTo(o2.getName());
	}
	
	
}

public class Examplerun {
	public static void main(String[] args) {
		List<Student1>studList=new ArrayList<>();
		studList.add(new Student1(60,"Vivek","AIML",8.3));
		studList.add(new Student1(64,"Shiva","CSE",7.5));
		studList.add(new Student1(16,"Aditya","DS",6.3));
		studList.add(new Student1(28,"Revanth","CS",7.9));
		studList.add(new Student1(33,"Ajay","ECE",6.9));
		studList.add(new Student1(45,"Karthik","EEE",5.2));
		// ascending order of the names
		System.out.println("The order of the students according to their names are:");
		System.out.println("********************************************************");
		Collections.sort(studList,new Mycomparator());
		studList.forEach(System.out::println);
		
		//Removing the elements
		String removalname="Ajay";
		Student1 toname=null;
		for(Student1 s:studList) {
			if(s.getName().equalsIgnoreCase(removalname)) {
				toname=s;
			}
		}
		if(toname!=null) {
			studList.remove(toname);
		}
		System.out.println("**************************************************************");
		System.out.println("Student list after removing Ajay:");
		System.out.println("*********************************");
		studList.forEach(System.out::println);
		System.out.println("******************************************************************");
		//searching an student details based on their id
		int id=60;
		System.out.println("Element searching: ");
		System.out.println("*********************");
		System.out.println();
		for(Student1 s:studList) {
			if(s.getRollno()==id) {
				System.out.println("ID: "+s.getRollno()+"\n"+"Name: "+s.getName()+"\n"+"Branch: "+s.getBranch()+"\n"+"GPA: "+s.getGpa());
			}
		}
	}
}

