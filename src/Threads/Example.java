package Threads;

import java.util.ArrayList;

public class Example {
	public static void main(String[] args) {
		ArrayList<Integer>prime=new ArrayList<>();
		for(int i=2;i<=1000;i++) {
			int count=0;
			for(int j=1;j<i;j++) {
				if(i%j==0) {
					count++;
				}
			}
			if(count==1) {
				prime.add(i);
			}
		}
		
		System.out.println(prime);
		
	}
	}	

	
