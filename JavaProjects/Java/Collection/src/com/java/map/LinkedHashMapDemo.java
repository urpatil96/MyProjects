package com.java.map;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Map<String, Integer> map = new LinkedHashMap<>();
		map.put("Umesh", 1);
		map.put("Sagar", 2);
		map.put("Vishal", 3);
		// Printing the HashMap

		System.out.println("Maps data is Name is :" + map);

		// Get the value of Vishal variable

		System.out.println(map.get("Vishal"));

		// get the keyset

		System.out.println("KaySet : " + map.keySet());

		// Getting values using values methods

		System.err.println("Value set is : " + map.values());

		// Getting ContainKey Methdos output

		boolean b = map.containsKey("Sagar");
		System.out.println("Values of ContainKey Methods :"
				+ (b ? "Yes" : "No"));

		// Getting ContainsValue output

		boolean c = map.containsValue(3);
		System.out.println("Value os ContainsValues Methods :"
				+ (c ? "Yes" : "No"));

	}

}
