package com.java.arraylist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

public class Test {

	private static Scanner scanner;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = new ArrayList<Integer>();
		// System.out.println(list);
		list.add(2);
		list.add(1);
		list.add(3);
		list.add(4);
		list.add(8);
		list.add(6);
		System.out.println("Array List :" + list);

		List<Integer> list1 = new LinkedList<Integer>();
		list1.add(2);
		list1.add(1);
		list1.add(3);
		list1.add(4);
		list1.add(8);
		list1.add(6);
		System.out.println("Linked List :" + list1);

		List<Integer> list3 = new Vector<>();
		list3.add(2);
		list3.add(1);
		list3.add(3);
		list3.add(4);
		list3.add(8);
		list3.add(6);
		System.out.println("Vector List :" + list3);

		Set<Integer> set = new HashSet<>();
		set.add(2);
		set.add(1);
		set.add(3);
		set.add(4);
		set.add(8);
		set.add(6);
		System.out.println("Hash Set :" + set);

		Set<Integer> set1 = new TreeSet<>();
		set1.add(2);
		set1.add(1);
		set1.add(3);
		set1.add(4);
		set1.add(8);
		set1.add(6);
		System.out.println("Tree Set :" + set1);

		Set<Integer> set2 = new LinkedHashSet<Integer>();
		set2.add(2);
		set2.add(1);
		set2.add(3);
		set2.add(4);
		set2.add(8);
		set2.add(6);
		System.out.println("Linked HashSet :" + set2);

		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("Harish", 2);
		map.put("Amol", 4);
		map.put("Ram", 3);
		map.put("ZZzz", 5);
		map.put("ccc", 1);

		System.out.println("Hash Map" + map);

		Map<String, Integer> map1 = new LinkedHashMap<>();
		map1.put("Harish", 2);
		map1.put("Amol", 4);
		map1.put("Ram", 3);
		map1.put("ZZzz", 5);
		map1.put("ccc", 1);

		System.out.println("LinkedHash Map" + map1);

		Map<String, Integer> map2 = new TreeMap<String, Integer>();
		map2.put("Harish", 2);
		map2.put("Amol", 4);
		map2.put("Ram", 3);
		map2.put("ZZzz", 5);
		map2.put("ccc", 1);

		System.out.println("Tree Map" + map2);
	
		scanner = new Scanner(System.in);
		System.out.println("Enter Elements to add in ArrayLlist");
		int n =	scanner.nextInt();
		if (!list.contains(n))
		{ 
			list.add(n); 
			}
		System.out.println(list);
		
	}

}
