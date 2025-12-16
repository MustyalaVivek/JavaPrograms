package Threads;
import java.util.*;
//3. Write a Java program to implement sleep() and join() methods
class Thread4 extends Thread{
	public void run() {
		for(int i=0;i<20;i+=2) {
			System.out.println(i);
			try {
			Thread.sleep(1000);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
	
}
class Thread5 extends Thread{
	public void run() {
		for(int i=1;i<20;i+=2) {
			System.out.println(i);
		}
	}
}
public class Problem3 {
	public static void main(String[] args) throws Exception{
		Thread4 t1=new Thread4();
		Thread5 t2=new Thread5();
		t1.start();
		t1.join();
		t2.start();
	}
}
