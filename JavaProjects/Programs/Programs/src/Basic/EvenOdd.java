package Basic;

import java.util.*;
class EvenOdd{
	private static Scanner scan;

	public static void main (String args []){
		int no;
		scan = new Scanner(System.in);
		System.out.println("Enter the No");
		no = scan.nextInt();
		if(no%2 == 0)
		{
			System.out.println("No Is Even "+no);
		}
		else
		{
			System.out.println("No is odd " +no);
		}
	}
}