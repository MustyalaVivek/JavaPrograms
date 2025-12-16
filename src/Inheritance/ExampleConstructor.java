package Inheritance;

public class ExampleConstructor {
	private int id;
	private String name;
	private static String company="Cognizant";
	private String role;
	private String city;
	public ExampleConstructor(int id,String name,String role) {
		this.id=id;
		this.name=name;
		this.role=role;
	}
	public ExampleConstructor(int id, String name, String role,String city) {
		this(id,name,role);
		this.city=city;
	}
	@Override
	public String toString() {
		return id + " "+name+" "+company+" "+role+" "+city;
	}
	
	public static void main(String[] args) {
		ExampleConstructor e=new ExampleConstructor(520, "Shiva","SDE","Vizag");
		System.out.println(e);
	}
	
}
