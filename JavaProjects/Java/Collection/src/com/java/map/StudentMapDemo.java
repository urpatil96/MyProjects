package com.java.map;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.java.arraylist.Student;

public class StudentMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//List for Alandi Students
		List<StudAlandi> list = new ArrayList<StudAlandi>();
		
		list.add(new StudAlandi(11, "Umesh"));
		list.add(new StudAlandi(22, "Ganesh"));
		list.add(new StudAlandi(33, "Ramesh"));
		list.add(new StudAlandi(44, "Suresh"));

		//Printing Array List for Alandi Students using foreach
		for (StudAlandi studAlandi : list) {
			
			//System.out.println("Alandi College Student Name :"+studAlandi.sName+ " And Id is :"+studAlandi.id);
		}
		
		//Creating 2nd Students list
		List<StudPune> list2 = new ArrayList<StudPune>();
		
		//Puting Pune Students info in the list
		
		list2.add(new StudPune(1, "Sagar"));
		list2.add(new StudPune(2, "Suraj"));
		list2.add(new StudPune(3, "Vishal"));
		list2.add(new StudPune(4, "Prasad"));
		
		//Printing the data from Pune College 
		
		Map<String, List> StudentMapDemo1 = new HashMap<>();
		
		StudentMapDemo1.put("Alandi", list);
		StudentMapDemo1.put("Pune", list2);
		
		StudentMapDemo1.put("Pune", list2).add(new StudPune(44, "Sunny"));
		
		//Print the Key
		Set<String> set = StudentMapDemo1.keySet();
		System.out.println(set);
		
		//Print the Values
		Collection<List> collections =  StudentMapDemo1.values();
		
				
		//Set<List> set = StudentMapDemo1.keySet(list.getClass());
		StudentMapDemo1.get(list2);
		for (StudPune studPune : list2) {
			
			System.out.println(studPune.id+studPune.sName);
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		}
		
		
		
		
	}

}
