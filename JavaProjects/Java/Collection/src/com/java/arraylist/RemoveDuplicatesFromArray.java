package com.java.arraylist;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class RemoveDuplicatesFromArray {
	public static void main(String[] args) {
		String[] users = { "Ram", "Shyam", "Ram", "Shyam", "Gopal" };

		Integer[] arr = { 1, 2, 3, 3, 3, 4, 4, 5, 6, 6, 7 };

		int[] temp = new int[arr.length]; // For Using 2nd Array Temp type

		int j = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] != arr[i + 1]) 
			{
				temp[j] = arr[i];
				//integers[j]=integers[i];
				j++;
			}
		}
		temp[j] = arr[arr.length - 1];
		// integers[j]=integers[integers.length-1];

		for (int i = 0; i < j + 1; i++) {

			System.out.println("Lean Array Lis " + temp[i]);
		}

		// Remove the duplicate elements from the array

		HashSet<String> hashSet = new HashSet<>();

		for (int i = 0; i < users.length; i++)
			hashSet.add(users[i]);

		for (String str : hashSet) {

			System.out.println(str);
		}

		// 2nd Approch using TreeSet--

		TreeSet<String> set = new TreeSet<>();

		System.out.println("Treeset:");
		for (int i = 0; i < users.length; i++)
			set.add(users[i]);

		for (String str : set) {

			System.out.println(str);
		}

		// 3rd Approch

		LinkedHashSet<String> hashSet2 = new LinkedHashSet<>();
		System.out.println("LinkedHashSet");
		for (int i = 0; i < users.length; i++) {
			hashSet2.add(users[i]);
		}
		for (String string : hashSet2) {
			System.out.println(string);
		}

	}
}
