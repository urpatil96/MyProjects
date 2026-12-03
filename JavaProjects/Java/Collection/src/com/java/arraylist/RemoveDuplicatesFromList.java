package com.java.arraylist;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicatesFromList {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();

		list.add("Ram");
		list.add("Shyam");
		list.add("Ram");
		list.add("Ramesh");

		System.out.println("ArrayList Is :" + list);

		List<String> list2 = new ArrayList<>();
		for (String string : list) {
			if (!list2.contains(string))
				list2.add(string);
		}
		for (String string : list2) {
			System.out.println(string);
		}
	}

}
