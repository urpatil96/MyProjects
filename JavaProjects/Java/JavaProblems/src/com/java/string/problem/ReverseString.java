package com.java.string.problem;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Approach 1:
		
		String str ="Umesh Patil";
		StringBuilder builder = new StringBuilder();
		builder.append(str);
		builder.reverse();
		System.out.println("Reveres String Approach 1 :");
		System.out.println(builder);
		
		//Approach 2:
		
		char arr[]=str.toCharArray();
		System.out.println("Reveres String Approach 2 :");
		for(int i = str.length()-1;i>=0;i--)
		{
			System.out.print(arr[i]);
			
		}
		
		//Approach 3:
		
		

	}

}
