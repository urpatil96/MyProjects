package com.java.problem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

 class Test {
	
	 public void a1()
		{
			System.out.println("This is A1 Methods");
		}
	 
	 
	 
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		HashMap<Integer, String> map = new HashMap<>();
        
		map.put(1, "A");
		map.put(2, "B");
		map.put(3, "C");
		map.put(4, "D");
		 
		System.out.println(map);
		 
		//Get iterator
		Iterator<Integer> iterator1 = map.keySet().iterator();
		 
		//Iterate over all keys
		while(iterator1.hasNext()) 
		{
		    Integer key = iterator1.next();
		    System.out.println( "Key : " + key + ", Value : " + map.get(key) );
		}
		
		
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("RAM");
		list1.add("WW");
		list1.add("CC");
		list1.add("ee");
		System.out.println(list1);

		Iterator<String> iterator = list1.iterator();
		while (iterator.hasNext()) {
			String ss = iterator.next();
			System.out.println(ss);
			if (ss.equals("WW"))
			{
				iterator.remove();
			}
		}
		System.out.println(list1);
	}

}
