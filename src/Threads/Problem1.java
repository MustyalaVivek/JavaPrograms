package Threads;
import java.util.*;
//1. Write a program to print "Good morning" and "Welcome" continuously on the screen in Java using threads
public  class Problem1 extends Thread{
		@Override
		public void run() {
			for(int i=0;i<10;i++) {
			System.out.println("Good Morning");
			try {
			Thread.sleep(500);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			}
		}
		public static void main(String[] args) {
			Problem1 t1=new Problem1();
			Problem1thread t2=new Problem1thread();
			t1.start();
			t2.start();
		}
		
		
	}


