package com.java.arraylist;

public class ObjectEquality {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee employee1 = new Employee(101, "Umesh", 10000);
		Employee employee2 = new Employee(101, "Umesh", 10000);
		
		/*if(employee1.equals(employee2))
			System.out.println("Objects are equal");
		else
			System.out.println("Objects are not equal");*/
		
		
		//Equality from java perspective
		/*Employee employee3 = employee2;
		System.out.println("Employee 2 : "+employee2);
		System.out.println("Employee 3 : "+employee2);
		if(employee3.equals(employee2))
			System.out.println("Objects are equal from Java perspective");
		
		employee3.setSalary(20000);
		System.out.println("Employee 2 : "+employee2);
		System.out.println("Employee 3 : "+employee3);*/
		
		//Approach 1 to check equality of the objects
		/*if(employee1.geteId() == employee2.geteId() && employee1.geteName().equals(employee2.geteName()))
			System.out.println("Objects are equal");
		else
			System.out.println("Objects are not equal");*/
		
		//Approach 2: By overriding equals method of Employee class
		if(employee1.equals(employee2))
			System.out.println("Objects are equal");
		else
			System.out.println("Objects are not equal");
	}

}
