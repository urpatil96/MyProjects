package com.java.arraylist;

import java.util.ArrayList;
import java.util.*;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 3,
				4, 6, 5, 5, 8, 7));
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		Collections.sort(list, Collections.reverseOrder());
		System.out.println(list);

		// Synchronized ArrayList()
		System.out.println(list);
		// Array move Set
		Set<Integer> list21 = new LinkedHashSet<>(list);
		System.out.println("Set :" + list21);
		// Set move to array
		ArrayList<Integer> removeDuplicate = new ArrayList<>(list21);
		System.out.println(removeDuplicate);
		// Synchronized Method call
		List<Integer> list2 = Collections.synchronizedList(new ArrayList<Integer>(Arrays.asList(1, 33,3, 3, 22, 1, 555, 66, 7, 9, 8)));
		System.out.println(list2);
		list.remove(3);
		list.set(2, 4);
		Iterator<Integer> iterator1 = list.iterator();
		while (iterator1.hasNext()) {
			System.out.println(iterator1.next());
		}
		List<Integer> list1 = new LinkedList<Integer>(Arrays.asList(3, 4, 5, 1,
				2, 6));
		System.out.println(list1);
		Vector<Integer> vector = new Vector<>(Arrays.asList(1, 2, 3, 5, 4, 7,
				6, 4));
		System.out.println(vector);

	}

}
