package com.java.linkedlist;

import java.util.LinkedList;

public class TestLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<String> ll = new LinkedList<String>();
		ll.add("Ratan");
		ll.add("Umesh");
		ll.add("Harish");
		ll.add(null);
		System.out.println(ll);
		System.out.println(ll.size());
		ll.addFirst("Sagar");
		ll.addLast("Vishal");
		System.out.println(ll.isEmpty());
		ll.set(3, "Viju");
		System.out.println(ll);
		System.out.println(ll.size());
		ll.removeFirst();
		ll.removeLast();
		System.out.println(ll);
		//ll.get(for(String ss:ll.))
	}

}
