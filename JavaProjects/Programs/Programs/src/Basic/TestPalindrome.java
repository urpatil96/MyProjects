package Basic;
//No which are same from start and end like 121 is palindrome 
import java.util.Scanner;

class TestPalindrome {
	private static Scanner scan;

	public static void main(String aregs[]){
		int n,r,revers=0;
		System.out.println("Enter the No");
		scan = new Scanner(System.in);
		n=scan.nextInt();
		
		System.out.println("Number for checking palindrome"+n);
		int temp=n;
		while(n>0){
		r=n%10;
		n=n/10;
		revers=revers*10+r;
		}
		if(temp==revers){
		System.out.println("Revers No is Palindrome "+revers);
		}
		else
			System.out.println("Revers No is Not Palindrome");
		
		
	}
}