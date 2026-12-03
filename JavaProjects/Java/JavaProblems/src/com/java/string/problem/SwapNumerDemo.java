package com.java.string.problem;

import java.util.Scanner;

public class SwapNumerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Without using third variable.
		int x,y;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Two Number :");//2,3
		x = scanner.nextInt();
		y = scanner.nextInt();
		
		System.out.println("Before Swapping X : "+ x + " Y :" +y );
		
		x=x+y;
		y=x-y;
		x=x-y;
		
		System.out.println("After Swapping X : "+ x + " Y :" +y);
		
		//with third Variable.
		
		int temp;
		System.out.println("Enter Two Number :");//2,3
		x = scanner.nextInt();
		y = scanner.nextInt();
		
		System.out.println(" 2nd Before Swapping X : "+ x + " Y :" +y );
		temp=x;
		x = y;
		y=temp;
		
		System.out.println("2nd After Swapping X : "+ x + " Y :" +y);
		
	}

}
