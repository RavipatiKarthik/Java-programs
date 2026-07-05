import java.util.Scanner;
import java.lang.System;
class Prime
{
	static void m1(double a)
	{
		int count=0;
		for(int i=1;i<=a;i++)
		if(a%i==0)
		count++;
		if(count==2)
		{
			System.out.println("Prime number");
		}
		else
		{
			System.out.println("Not a Prime number");
		}
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		double a = sc.nextDouble();
		m1(a);
	}
}