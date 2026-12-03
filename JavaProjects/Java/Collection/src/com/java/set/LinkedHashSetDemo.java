package com.java.set;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedHashSet<String> ste = new LinkedHashSet<>();

		// Add an element to the LinkedHashSet
		ste.add("Ram");
		ste.add("Sagar");
		ste.add(null);

		// Print elements of linkedHashSet
		System.out.println(ste);

		// Print the size of LinkedHashSe
		System.out.println(ste.size());

		// Check whether LinkedHashSet contains String "Ram"
		System.out.println(ste.contains("Ram"));
	}

}
