package com.java.problem;

import java.util.Scanner;

public class MatrixDemo {

	private static Scanner scanner;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int r, c;
		scanner = new Scanner(System.in);
		System.out.println("Enter the number of rows in the Matrix:");
		r = scanner.nextInt();
		System.out.println("Enter the number of colums in the Matrix:");
		c = scanner.nextInt();
		int matrix[][] = new int[r][c];
		System.out.println("Enter the Element of Matrix:");
		for (int i = 0; i < r; i++) {
			for (int j = 0; j < c; j++) {
				matrix[i][j] = scanner.nextInt();
			}
		}
		for (int i = 0; i < r; i++) {
			for (int j = 0; j < c; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
	}

}
