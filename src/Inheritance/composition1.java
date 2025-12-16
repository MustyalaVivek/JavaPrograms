package Inheritance;
class Book{
	private String bookname;
	private int pages;
	private int cost;
	public Book(String bookname, int pages, int cost) {
		super();
		this.bookname = bookname;
		this.pages = pages;
		this.cost = cost;
	}
	public String disp() {
		return bookname+" "+pages+" "+cost;
	}
	
}
class Author{
	private String authorname;
	private Book bookname;
	private int age;
	public Author(String authorname, Book bookname, int age) {
		super();
		this.authorname = authorname;
		this.bookname = bookname;
		this.age = age;
	}
	public void disp2() {
		System.out.println(authorname+" "+bookname+" "+age);
	}
}
public class composition1 {
	public static void main(String[] args) {
		Book b=new Book("Wings of fire",1550,300);
		System.out.println(b.disp());
		Author a=new Author("Abdul Kalam",b,75);
		//that means inorder to take object reference variable inside a constructor 
		//of another class without overriding the tostring method then the hexadecimal address will be passed
		a.disp2();
	}
	
}
