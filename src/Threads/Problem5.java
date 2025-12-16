package Threads;
import java.util.*;
class Prime extends Thread{
	ArrayList<Integer> primes=new ArrayList<>();
	@Override
	public void run() {
		for(int i=2;i<=1000;i++) {
			int count=0;
			for(int j=2;j<i;j++) {
				if(i%j==0) {
					count++;
				}
			}
			if(count==0) {
				primes.add(i);
			}
		}
		System.out.println("Thread 1 execution: ");
		try {
			for(int num:primes) {
				System.out.print(num+" ");
				Thread.sleep(100);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
class Fibonacci extends Thread{
	ArrayList<Integer>fib=new ArrayList<>();
	@Override
	public void run() {
		int a=0;
		int b=1;
		fib.add(a);
		fib.add(b);
		int c=a+b;
		while(c<1000) {
			fib.add(c);
			a=b;
			b=c;
			c=a+b;
		}
		System.out.println();
		System.out.println("Thread2 execution:");
		try {
			for(int nums:fib) {
			System.out.print(nums+" ");
			Thread.sleep(1000);
		}
		}
		catch(Exception e) {
			e.printStackTrace();;
		}
		
	}
}
class Common extends Thread{
	ArrayList<Integer>fib;
	ArrayList<Integer>primes;
	Common(ArrayList<Integer>fib,ArrayList<Integer>primes){
		this.fib=fib;
		this.primes=primes;
	}
	@Override
	public void run() {
		ArrayList<Integer>com=new ArrayList<>(primes);
		com.retainAll(fib);
		System.out.println();
		System.out.println("Thread 3 execution: ");
	try {
		for(int nums:com) {
			System.out.print(nums+" ");
			Thread.sleep(1000);
		}
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	
	}
}
public class Problem5 {
	public static void main(String[] args) throws Exception {
		Prime p=new Prime();
		p.start();
		p.join();
		Fibonacci fb=new Fibonacci();
		fb.start();
		fb.join();
		Common common=new Common(fb.fib,p.primes);
		common.start();
	}
}

