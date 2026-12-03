package com.java.stack;

import java.util.Stack;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Stack<String> stack = new Stack<String>();
		System.out.println("Empty Stack :"+stack);
		System.out.println("Pop Operation on Empty Stack what is the results :"+stack.pop());
		
		stack.push("Umesh");
		stack.push("sagar");
		stack.add("Vishal");
		
		System.out.println(stack);
		System.out.println(stack.search("sagar"));
		stack.pop();
		System.out.println(stack);
		System.out.println(stack.peek());
		System.out.println(stack.isEmpty());
		stack.clear();
		System.out.println(stack);
	}

}
