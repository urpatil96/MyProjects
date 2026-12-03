package Basic;

//Number is divided in only self and 1 that called Prime no.
import java.util.*;

class PrimeNumber{
	private static Scanner scan;

	public static void main(String args[]){
		int no;
		boolean isPrime = false;
		System.out.println("Enter the No");
		scan = new Scanner(System.in);
		no = scan.nextInt();
		
		for(int i=2 ; i< no ; i++){
			if(no % i == 0){
				isPrime = false;
				
			//	System.out.println("not Prime");
				break;
				}
				else{
					isPrime = true;
					//System.out.println("No Is Prime");
				}
		}
		if(isPrime)
		{
			System.out.println(no + " Numebr is Prime");
			
		}
		else
		{
			System.out.println(no + " Number is not prime");
		}
	}
}