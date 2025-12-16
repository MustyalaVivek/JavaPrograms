package Files;
//10. Implement a Java program that models a Library. Create 
//classes for Library, Book, and 
//Author. Ensure that the Library class aggregates a collection of 
//Book objects, and each Book 
//object has an aggregation relationship with an Author object. 
class Author{
	private String name;
	private int age;
	private int booksno;
	public Author(String name, int age, int booksno) {
		super();
		this.name = name;
		this.age = age;
		this.booksno = booksno;
	}
	@Override
	public String toString() {
		return "Authorname:"+name +"\n"+"Age: "+age+"\n" +"No.of books:"+booksno;
	}
	
}
class Book {
	private Author author;
	private String name;
	private int numberofpages;
	public Book(Author author, String name, int numberofpages) {
		super();
		this.author = author;
		this.name = name;
		this.numberofpages = numberofpages;
	}
	@Override
	public String toString() {
		return author +"\n"+"Book Name: "+name+"\n"+"No.of.pages:"+numberofpages;
	}
}
class Library{
	private String place;
	private String bookszonor;
	private Book name;
	public Library(String place,  String bookszonor, Book name) {
		super();
		this.place = place;
		this.bookszonor = bookszonor;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Place: "+place+"\n"+"Bookszonor: "+bookszonor+"\n"+"Name: "+name;
	}
}





public class PracticeAggregation {
	public static void main(String[] args) {
		Author a =new Author("Abdul Kalam",55,300);
		System.out.println("Author Details:");
		System.out.println(a);
		System.out.println("***********************************************************");
		Book b=new Book(a, "Wings of Fire", 370);
		System.out.println("Book Details");
		System.out.println(b);
		System.out.println("************************************************************");
		Library l=new Library("Hyderabad", "Motivation", b);
		System.out.println("Library Details:");
		System.out.println(l);
	}
	

}
