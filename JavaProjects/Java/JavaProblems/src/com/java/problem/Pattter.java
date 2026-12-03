package com.java.problem;

import java.util.Scanner;

public class Pattter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		System.out.println("Enter the number to want print the patteren :");
		Scanner scanner = new Scanner(System.in);
		int no = scanner.nextInt();
		for(int i = 1; i<=no;i++)
		{
			for(int j = 0; j<(no-i);j++)
			{
				System.out.print(" ");
			}
			for(int k = 0; k<(i*2-1);k++)
			{
				System.out.print("*");
			}
				System.out.println("");
		}
		
	}

}
