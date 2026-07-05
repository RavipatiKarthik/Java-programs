import java.util.Scanner;
import java.lang.System;
class Cond
{
	static void m1(int a)
	{
		if(a==70)
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("No");
		}
		
	}	
	static void m2(int b)
	{
		if(b>=150)
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("No");
		}	
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		m1(a);
		int b = sc.nextInt();
		m2(b);
		
	}
} 


