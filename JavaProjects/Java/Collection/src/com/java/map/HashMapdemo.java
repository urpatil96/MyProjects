package com.java.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// HashTable
		// Map<String , Integer> map = new Hashtable<>();

		// Create HashMap for name and id-
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("Umesh", 1);
		map.put("Sagar", 2);
		map.put("Vishal", 3);
		map.put("SS", null);
		map.put("ddd", null);
		// Printing the HashMap

		System.out.println("Maps data is Name is :" + map);

		// get the keyset
		Set<String> set = map.keySet();
		System.out.println("KaySet : " + set);

		// Getting values using values methods
		Collection<Integer> collection = map.values();
		System.out.println("Value set is : " + collection);

		// Entry Methods
		Set<Entry<String, Integer>> entries = map.entrySet();
		//Printing the entry set using iterator
		Iterator<Entry<String, Integer>> iterator = entries.iterator();
		while(iterator.hasNext())
			
		for (Entry<String, Integer> entry : entries) {
			System.out.println(entry.getKey() + entry.getValue());

			// Getting ContainKey Methdos output

			boolean b = map.containsKey("Sagar");
			System.out.println("Values of ContainKey Methods is :"
					+ (b ? "Yes" : "No"));

			// Getting ContainsValue output

			boolean c = map.containsValue(3);
			System.out.println("Value os ContainsValues Methods is:"
					+ (c ? "Yes" : "No"));

		}
	}

}
