package com.java.set;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// String [] str ={"Ram","Sagar","Umesh"};

		HashSet<String> hashSet = new HashSet<>();
		hashSet.add("Ram");
		hashSet.add("Sagar");
		hashSet.add("Sagar");
		hashSet.add(null);

		System.out.println(hashSet);
		System.out.println(hashSet.size());
		hashSet.remove("Sagar");
		System.out.println(hashSet);

	}

}
