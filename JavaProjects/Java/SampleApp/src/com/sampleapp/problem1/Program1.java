package com.sampleapp.problem1;

import java.util.HashMap;

/*
 * This program is used to find the sum of numbers from array which is equal to target number
 */
public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int[] arr = new int[4];
		int[] arr = {10, 15, 2, 7};
		int targetSum=22;
		
		//Approach:1
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]+arr[j]==targetSum)
				{
					System.out.println("Elements \n"+arr[i]+" , "+arr[j]);
				}
				
			}
		}
		
		System.out.println("============= Using Approach 2:");
		//Approach 2: Using Collection API: HashMap
		HashMap<Integer, Integer> map = new HashMap<>();
		for(int i=0;i<arr.length;i++)
		{
			int number = arr[i];
			if(!map.containsKey(number))
			{
				int key=targetSum-number;
				int value=number;
				map.put(key, value);
				
			}
			else
			{
				System.out.println(map.get(number)+","+number);
			}
		}
		
		//Approach 3: Using while loop, start and end index to find the TargetSum
				
		//Assignment
		//Take below inputs from user
		//Number of elements in array : Size of array
		//Take/Scan all the numbers of the array : arr[] values
		//Take targetSum
		
		//Read and practice HashMap
		
	}
	
	//Core Java:
	//Variable Declaration, Object Creation, Loop : for, while, do-while, Exception Handling - try, catch, finally, throw, throws, try with resource
	//Oops major pillars: Abstraction, Encapsulation, Inheritance, Polymorphism, 
	//Threading, IO, Serialization, Generics, 
	//Collections: List: Vector, ArrayList, Map : HashMap, TreeMap, LinkedHashMap, Set: HashSet, TreeSet, LinkedHashSet, Queue, Deque
}































