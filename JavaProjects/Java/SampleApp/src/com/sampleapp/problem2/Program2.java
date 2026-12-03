/*
 * Given an array of integers, return a new array such that each element at index i of the new array is the product of all the numbers in the original array except the one at i.

For example, if our input was [1, 2, 3, 4, 5], the expected output would be [120, 60, 40, 30, 24]. If our input was [3, 2, 1], the expected output would be [2, 3, 6].
 */


package com.sampleapp.problem2;

public class Program2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr1[] = {1,2,3,4,5};
		int resultarr[] = new int [arr1.length];
		
		//Approach 1:
		for(int i=0;i<arr1.length;i++)
		{
			int result =1;
			for(int j=0;j<arr1.length;j++)
			{
				if(arr1[i]!=arr1[j])
				{
					result=result*arr1[j];
				}
			}
			System.out.println("Result "+result);
			resultarr[i]=result;
			
		}
		for(int i=0;i<resultarr.length;i++)
		{
		System.out.println("Final Result "+resultarr[i]);
		}
		
		//Approach 2:
		/**Product = 120
		 * 1 = 120
		 * 2 = 60
		 * 3 = 40
		 * 4 = 30
		 * 5 = 24
		 */
		
		/** Product = 6
		 * 3 = 2
		 * 2 = 3
		 * 1 = 6
		 */
		 //one for loop to get the product of all numbers
		//other for loop to divide the product 
		
		//Core Java
		//SQL
		//REST
		
		
	}

}
