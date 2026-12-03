package com.java.arraylist;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddElemIfArrayNot {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<Integer>();
		list.add(2);
		list.add(22);
		list.add(23);
		list.add(24);

		Scanner scanner = new Scanner(System.in);

		// list.add(n);
		System.out.println("Enter Elements to add");
		int n = scanner.nextInt();
		if (!list.contains(n)) {
			list.add(n);
		}

		System.out.println(list);
		
	}
}
