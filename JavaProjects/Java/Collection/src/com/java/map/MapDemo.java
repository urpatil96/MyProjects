package com.java.map;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

/**
 * 
 * @author umpatil
 * This is the assignment for Map api from java.util package. 
 */
public class MapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create Map to store the employeeName, Salary
		Map<String, Double> employeeSalaryMap = new LinkedHashMap<String, Double>();
		// put the records in the map
		employeeSalaryMap.put("Umesh", 500.80);
		employeeSalaryMap.put("Ramesh", 1500.80);
		employeeSalaryMap.put("Suresh", 600.80);
		employeeSalaryMap.put("Jignesh", 800.80);
		employeeSalaryMap.put("Kedar", 900.80);

		// print the map
		System.out.println("Employees with salary : " + employeeSalaryMap);

		// Update the salary
		employeeSalaryMap.put("Umesh", 1000.98);

		// print the map
		System.out.println("Employees with salary : " + employeeSalaryMap);

		// Get the salary of "Ramesh"
		double salaryOfRamesh = employeeSalaryMap.get("Ramesh");
		System.out.println("Salary of Ramesh : " + salaryOfRamesh);

		// Remove the Kedar from employeeSalaryMap
		double value = employeeSalaryMap.remove("Kedar");
		System.out.println("Kedar is removed from map with value : " + value);

		// print the map
		System.out.println("Employees with salary : " + employeeSalaryMap);

		// Print only keys i.e. employeeName
		Set<String> employeeNames = employeeSalaryMap.keySet();
		System.out.println("Employee Names : " + employeeNames);

		// Print only values i.e. salary
		Collection<Double> salaries = employeeSalaryMap.values();
		System.out.println("Employee Salaries : " + salaries);

		// Check if Umesh is present in map
		boolean isPresent = employeeSalaryMap.containsKey("Umesh");
		System.out.println("Umesh is : " + (isPresent ? "present" : "absent"));

		// Iterate Map : Using Iterator
		Set<String> names = employeeSalaryMap.keySet();
		Iterator<String> iterator = names.iterator();
		while (iterator.hasNext()) {
			String keyName = iterator.next();
			Double valSalary = employeeSalaryMap.get(keyName);
			System.out.println("Name : " + keyName + ", Salary : " + valSalary);
		}

		// Iterate Map : Using foreach
		for (Entry<String, Double> entry : employeeSalaryMap.entrySet()) {
			System.out.println(entry.getKey() + ", " + entry.getValue());
		}

	}

}
