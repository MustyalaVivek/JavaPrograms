package com.company.hr;
import java.util.*;
public class Example {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int arr[]=new int[6];
	System.out.println("Enter array elements:");
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();
	}
	System.out.println("Enter the value of k");
	Arrays.sort(arr);
	int k=sc.nextInt();//represents kth number
	int largest=arr[arr.length-k];
	System.out.println("The nth largest element is:"+largest);
	int smallest=arr[k-1];
	System.out.println("The nth smallest element is:"+smallest);
	
	
}
}
