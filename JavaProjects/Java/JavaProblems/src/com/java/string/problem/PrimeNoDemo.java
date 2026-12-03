package com.java.string.problem;

import java.util.Scanner;

public class PrimeNoDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int no,temp;
		boolean isPrime=true;
		/*Scanner scanner = new Scanner(System.in);
		System.out.println("Enter No to Check whether Prime or Not :");
		no = scanner.nextInt();
		
		for(int i=2;i<=no/2;i++)
		{
			temp = no%i;
			if(temp == 0)
			{
				isPrime = false;
				break;
			}	
		}if(isPrime)
			System.out.println(no + " No is Prime");
			else
				System.out.println(no + " No is Not Prime");
		*/
		int j,i;
		for(i=1;i<=100;i++)
		{
			for(j=2;j<=i/2;i++)
			{
				temp=i%j;
				if(temp==0)
				{
					isPrime = false;
							break;
				}
			}if(isPrime)
				System.out.println(j+"No is Prime");
			else
				System.out.println(j+"Not Prime");
		}
		
	}

}
