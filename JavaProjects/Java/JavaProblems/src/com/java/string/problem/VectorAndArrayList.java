package com.java.string.problem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Vector;

public class VectorAndArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="Sandeep";
		String string = "Ram";
		String string2 = "Shyam";
		LinkedList<String> arrayList = new LinkedList<>();
		Vector<String> vector = new Vector<>();
		arrayList.add(str);
		vector.add(str);
		System.out.println("ArrayList : "+arrayList.size());
		System.out.println("Vector : "+vector.size());
		System.out.println("ArrayList Contains: "+arrayList.contains(str));
		System.out.println("Vector Contains : "+vector.contains(str));
		arrayList.remove(str);
		vector.remove(str);
		System.out.println("ArrayList : "+arrayList.size());
		System.out.println("Vector : "+vector.size());
		
		arrayList.add(str);
		arrayList.add(string);
		arrayList.add(string2);
		arrayList.add(string);
		
		//Iterate the list using iterator
		Iterator<String> iterator = arrayList.iterator();
		while(iterator.hasNext()){
			string = iterator.next();
			System.out.println("List element : "+string);
		}
		
		//Iterate using for loop
		for(int i = 0; i < arrayList.size(); i++){
			System.out.println("List Element Using For : "+arrayList.get(i));
		}
		
		//Iterate using foreach
		for (String string3 : arrayList) {
			System.out.println("List Element Using Foreach : "+string3);
		}
		
		//Iterate using foreach loop java 8
		System.out.println("Iterate using foreach loop java 8");
		arrayList.forEach(System.out::println);
	}

}
