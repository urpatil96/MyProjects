package com.sampleapp.problem1;

import java.util.Scanner;

import org.omg.Messaging.SyncScopeHelper;


public class Solution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int no;
		int targetSum;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Array Size");
		no= scanner.nextInt();
		int a[] = new int[no];
		System.out.println("Enter Array Elements");
		
        for(int i = 0; i < no; i++)

        {
            a[i] = scanner.nextInt();
        }
        System.out.println("Arrey Elements Are:");
        for(int i = 0; i < no; i++)
        {
        	System.out.println(a[i]);
        }
        System.out.println("Enetr Sum Elements");
        targetSum = scanner.nextInt();
        for(int i=0;i<a.length;i++)
        {
        	for(int j=i+1;j<a.length;j++)
        	{
        		if(a[i]+a[j]==targetSum)
        		{
        			System.out.println("Elements \n"+a[i]+" , "+a[j]);
        		}
        		
        	}
        }
	}

}
