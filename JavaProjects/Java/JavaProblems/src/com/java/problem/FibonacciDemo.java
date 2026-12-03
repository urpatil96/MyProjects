package com.java.problem;

import java.util.Scanner;

class FibonacciDemo {

	public static void main(String[] args) {
		
		int a=0,b=0,c=1;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the no to print fibonacci series :");
		int no = scanner.nextInt();
		for(int i=0;i<=no;i++)
		{
			a=b;
			b=c;
			c=a+b;
			
		}System.out.println("Fibonacci Series Numbers Are :");
		System.out.print(" "+a);
		
	}

}
