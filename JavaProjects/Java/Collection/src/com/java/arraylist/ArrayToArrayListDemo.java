package com.java.arraylist;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class ArrayToArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] arr = { "Uemsh", "Sagar", "Vushal" };
		Integer[] arr1 = { 1, 2, 3, 5, 4, 8, 7 };

		// Convert the String Array to List
		List<String> list = Arrays.asList(arr);
		System.out.println(list);

		// Convert the Integer Array to List
		List<Integer> list2 = Arrays.asList(arr1);
		System.out.println(list2);

		// Reverse the ArrayList
		Collections.reverse(list2);
		System.out.println(list2);

		Stack<Integer> stack = new Stack<Integer>();
		stack.push(1);
		stack.push(4);
		stack.push(3);
		stack.push(2);

		System.out.println(stack);

		List<Stack> list3 = Arrays.asList(stack);
		System.out.println(list3);

		List<?> list4 = LinkedList(Arrays.asList(arr1));
		for (Iterator<?> iterator = list4.iterator(); iterator.hasNext();) {
			Object object = iterator.next();
		}

	}

	private static List<?> LinkedList(List<Integer> asList) {
		// TODO Auto-generated method stub
		return null;
	}

}
