package Basic;
//Multiply by no of time like 5 factorial is 5*4*3*2*1  ==120
import java.util.*;
class Factorial{
	private static Scanner scan;

	public static void main(String args[]){
		int no,fact=1;
		scan = new Scanner(System.in);
		System.out.println("Enter the No");
		no = scan.nextInt();
		for(int i = no ; i >= 1; i--){
			fact=fact*i;
		}
		System.out.println("Factorial of the " +no+ " is " + fact);

	}
}
