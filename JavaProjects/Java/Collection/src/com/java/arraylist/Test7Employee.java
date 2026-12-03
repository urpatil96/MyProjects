package com.java.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Test7Employee {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(1, "Sagar", 150000));
		list.add(new Employee(1,"dd",44));
		list.add(new Employee(3, "Umesh", 50000));
		list.add(new Employee(2, "Prasad", 70000));
		list.add(new Employee(4, "Saheb", 120000));
		
		//Size
		System.out.println("List size : "+list.size());
		
		//Check whether new Employee(3, "Umesh", 50000) is present in the list
		Employee tempEmp =  new Employee(3, "Umesh", 50000);
		for (Employee employee : list) {
			
			//approach 1: equals method of Object class
			//equals does not work here, without overriding equals method of Employee class
			/*if(employee.equals(tempEmp)){
				System.out.println("Found Match..");
				break;
			}*/
			
			//Approach 2: Working approach but not efficient since iterating multiple records
			if(employee.geteId() == tempEmp.geteId() && employee.geteName().equals(tempEmp.geteName())){
				System.out.println("Found Match..");
				break;
			}
			
		}
		
		//Approach 3: Ovveriding equals method of Employee class
		boolean result  = list.contains(new Employee(3, "Umesh", 150000));
		System.out.println("result : "+result);
		System.out.println("Done with for loop.");
		
		
		

	}

}
