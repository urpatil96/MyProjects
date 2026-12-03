package com.sampleapp.problem1;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Employee Name : String, Employee Salary : Double
		//Create Map
		Map<String, Double> employeeSalaryMap = new HashMap<>();
		employeeSalaryMap.put("Umesh", 400000.00);
		employeeSalaryMap.put("Vishal", 1000000.00);
		employeeSalaryMap.put("Sagar", 1000.00);
		employeeSalaryMap.put("Kaushal", 200000.00);
		
		for(Double i : employeeSalaryMap.values())
		{
			System.out.println(i);
		}
		for(String i: employeeSalaryMap.keySet())
		{
			System.out.println(i);
		}
		//Print Map
				System.out.println("Map : "+employeeSalaryMap);
				
				//Get the salary of Umesh
				double salary = employeeSalaryMap.get("Umesh");
				System.out.println("Salary of Umesh : "+salary);
				
				//Check whether key is present in Map
				System.out.println("Check Vishal is present in Map : "+employeeSalaryMap.containsKey("Vishal"));
				System.out.println("Check Vishal is present in Map : "+employeeSalaryMap.containsKey("Prasad"));
						
	}

}
