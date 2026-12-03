package Basic;
//Fibonacci series is 0 1 1 2  3 5 8 13 21 34
class TestFibo
{	
	public static void main(String args[])
	{
		int a=0,b=1,c;
		System.out.println(a);
		System.out.println(b);
		c=a+b;
		System.out.println(c);
		while(c<89)
		{
		a=b;
		b=c;
		c=a+b;
		System.out.println(c);
		}
		
	/*	a=b;
		b=c;
		c=a+b;
		System.out.println(c);
		
		a=b;
		b=c;
		c=a+b;
		System.out.println(c);

		a=b;
		b=c;
		c=a+b;
		System.out.println(c);
		
		a=b;
		b=c;
		c=a+b;
		System.out.println(c);


		a=b;
		b=c;
		c=a+b;
		System.out.println(c); */



	}
}