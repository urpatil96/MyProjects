package com.sampleapp.problem2;


/*
 * input
 * 1
 * 2
 * 3
 * 4
 * 5
 * Output will be product of all no--120
 */
public class Solution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = {1,2,3,4,5};
		int product = 1;
		//int no = 1;
		for(int i=0;i<arr.length;i++)
			{
				product =product*arr[i];
			
			}
				System.out.println("Product of Array is:"+product);
				int no = 1;
				for(int j=0;j<arr.length;j++)
					{
						no=product/arr[j];
						System.out.println("List : "+no);
				
					}
		
		
	}

}
