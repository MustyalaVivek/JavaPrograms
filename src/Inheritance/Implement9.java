package Inheritance;
public class Implement9 {
	public void createShape() {
		shape9 s=new shape9() {
			void draw() {
				System.out.println("Triangle is drawn!!!");
			}
		};
		s.draw();
	}

}
