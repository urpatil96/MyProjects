package com.java.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StringEquality {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String string1 = "Abc";
		String string2 = "Abc";
		String string3 = new String("Abc");

		System.out.println("string1 == string2 : " + (string1 == string2));

		System.out.println("string1 equals string2 : "
				+ (string1.equals(string2)));

		System.out.println("string1 == string3 : " + (string1 == string3));

		System.out.println("string1 equals string3 : "
				+ (string1.equals(string3)));

		Integer[] numbers = new Integer[] { 15, 11, 9, 55, 47, 18, 1123, 520,
				366, 420 };
		List<Integer> numbersList = Arrays.asList(numbers);

		// Sort the list
		Collections.sort(numbersList, Collections.reverseOrder());

		// Print list to confirm
		System.out.println(numbersList);

		HashMap<Integer, String> unSortedMap = new HashMap<>();

		unSortedMap.put(50, "Alex");
		unSortedMap.put(20, "Charles");
		unSortedMap.put(60, "Brian");
		unSortedMap.put(70, "Edwin");
		unSortedMap.put(120, "George");
		unSortedMap.put(10, "David");

		// LinkedHashMap preserve the ordering of elements in which they are
		// inserted
		LinkedHashMap<Integer, String> sortedMap = new LinkedHashMap<>();

		unSortedMap.entrySet().stream().sorted(Map.Entry.comparingByValue())
				.forEachOrdered(x -> sortedMap.put(x.getKey(), x.getValue()));

		// Collections.sort(unSortedMap,NameSorter());
		System.out.println(sortedMap);

		ArrayList<Employee> list = new ArrayList<>();

		System.out.println(list);
		// Assignments:
		// 1 : Check string equality and equals
		// 2 : Check Primitives equality
		// 3 : Check Custom Object equality

	}

}
