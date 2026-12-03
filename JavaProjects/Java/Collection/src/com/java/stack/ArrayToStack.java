package com.java.stack;

import java.util.Stack;

public class ArrayToStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String[] str = {"Sagar","Umesh","Harish"};
		Stack<String> s1 = new Stack<String>();
		
		for(String i:str)
		{
			s1.push(i);
			System.out.println(i);
		}
		System.out.println(s1);
	}

}
