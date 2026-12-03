package com.java.set;

import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TreeSet<String> treeSet = new TreeSet<>();
		treeSet.add("Ram");
		treeSet.add("Sagar");
		// treeSet.add("Sagar");
		treeSet.add(null);

		System.out.println(treeSet);
		System.out.println(treeSet.size());
		treeSet.remove("Sagar");
		System.out.println(treeSet);
		System.out.println(treeSet.contains("Ram"));
	}

}
