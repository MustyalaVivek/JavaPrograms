package Threads;
//2.  Demonstrate gerPriority() and setPriority() , currentThread() methods in Java threads.
class Thread1 extends Thread {
	@Override
	public void run() {
		System.out.println("The name of the thread in thread1 class is :"+currentThread().getName());
	}
		
	}
class Thread2 extends Thread{
	@Override
	public void run() {
		System.out.println("The name of the thread in thread2 class is :"+currentThread().getName());
	}
}
class Thread3 extends Thread{
	@Override
	public void run() {
		System.out.println("The name of the thread in thread3 class is : "+currentThread().getName());
	}
}
public class Problem2{
	public static void main(String[] args) {
		Thread1 t1=new Thread1();
		Thread2 t2=new Thread2();
		Thread t3=new Thread3();
		t1.start();
		t2.start();
		t3.start();
		System.out.println("The priority before setting is:"+t1.getPriority());
		System.out.println("The priority before setting is:"+t2.getPriority());
		System.out.println("The priority before setting is:"+t3.getPriority());
		t1.setPriority(Thread.MAX_PRIORITY);
		t2.setPriority(2);
		t3.setPriority(5);
		System.out.println("The priority after setting:"+t1.getPriority());
		System.out.println("The priority after setting:"+t2.getPriority());
		System.out.println("The priority after setting:"+t3.getPriority());
		t1.setName("First Thread");
		t2.setName("");
		
	}
}
