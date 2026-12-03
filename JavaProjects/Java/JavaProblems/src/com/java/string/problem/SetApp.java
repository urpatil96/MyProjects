package com.java.string.problem;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetApp {

	public static void main(String[] args) {
		
		String string1 = "Amol";
		String string2 = "Shyam";
		String string3 = "Kedar";
		String string4 = "Shyam";
		Set<String> hashSet = new HashSet<>();
		Set<String> treeSet = new TreeSet<>();
		Set<String> linkedHasSet = new LinkedHashSet<>();
		hashSet.add(string1);
		hashSet.add(string2);
		hashSet.add(string3);
		hashSet.add(string4);
		System.out.println("HashSet : "+hashSet);
		
		//TreeSet
		treeSet.add(string1);
		treeSet.add(string2);
		treeSet.add(string3);
		treeSet.add(string4);
		System.out.println("TreeSet : "+treeSet);
		
		//LinkedHashSet
		linkedHasSet.add(string1);
		linkedHasSet.add(string2);
		linkedHasSet.add(string3);
		linkedHasSet.add(string4);
		System.out.println("LinkedHasSet : "+linkedHasSet);
	}
	
}
