package Inheritance;

public class copyConstructor {
	private int rollno;
	private String name;
	private String college;
	private String course;
	public copyConstructor(int rollno, String name, String college, String course) {
		this.rollno = rollno;
		this.name = name;
		this.college = college;
		this.course = course;
		
	}
	public copyConstructor(copyConstructor c) {
		this.rollno=c.rollno;
		this.name=c.name;
		this.college=c.college;
		this.course=c.course;
	}
	void disp() {
		System.out.println("Rollno: "+rollno+" \nName: "+name+" \nCollege: "+college+" \nCourse: "+course);
	}
	public static void main(String[] args) {
		copyConstructor c=new copyConstructor(33,"Vivek","MREC","CSE");
		copyConstructor c1=new copyConstructor(c);
		c1.disp();
		
		
	}
	
}
