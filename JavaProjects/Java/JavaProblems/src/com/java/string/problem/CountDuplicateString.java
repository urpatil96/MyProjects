package com.java.string.problem;

import java.util.Scanner;

public class CountDuplicateString {

	public static void main(String[] args) {
		
	
		int count=0;
		String str = "";
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the string which have duplicate :");
		str = scanner.nextLine();
		char[] arr = str.toCharArray();
		System.out.println("Duplicate Character is :");
		for(int i=0;i<str.length();i++)
		{
			for(int j=i+1;j<str.length();j++)
			{
				if(arr[i] == arr[j])
				{
					System.out.println(arr[j]);
					count++;
					break;
				}
			}
		}
		}

}
