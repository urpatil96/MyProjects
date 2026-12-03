package com.java.problem;

import java.util.Scanner;

public class FindTwoLargestNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int large=0,seclarge=0;
		//int [] arr =  {12,22,3,22,3,44,5,333,4}; 
		Scanner scanner = new Scanner(System.in);
		System.out.println("Size of Array :");
		int no=scanner.nextInt();
		System.out.println("Array Elements are :");
		int arr[]= new int [no];
		for(int i=0;i<no;i++)
		{
			arr[i]=scanner.nextInt();
		}
		for(int i=0;i<no;i++)
		{
			if(arr[i]>large)
			{
				seclarge = large;
				large = arr[i];
			}	else if(arr[i]>seclarge)
				{
					seclarge = arr[i];
				}
		}
		System.out.println("Largest No is :"+large);
		System.out.println("Second Largest No is :"+seclarge);


	}

}
