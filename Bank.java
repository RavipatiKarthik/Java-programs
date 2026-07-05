import java.util.Scanner;
import java.util.ArrayList;
class Bank
{
	int c=0;
	void m1(ArrayList<Integer> ar)
	{
		for(int i=0;i<ar.size();i++)
		{
			if(ar.get(i) > 5)
			{
				System.out.println(i+" member is "+"Eligible for bonus");
				c++;
			}
		}
		System.out.printf(c+" members are Eligible for bonus");	
	}
	void m2(ArrayList<Integer> ar1)
	{
		for(int i=0;i<ar1.size();i++)
		{
			if(ar1.get(i) > 5)
			{
				System.out.println(i+" member is "+"Eligible for bonus");
			}
		}
		System.out.println(c+" members are Eligible for bonus");	
	}
	void m3(ArrayList<Integer> ar2)
	{
		for(int i=0;i<ar2.size();i++)
		{
			if(ar2.get(i) > 5)
			{
				System.out.println(i+" member is "+"Eligible for bonus");
			}
		}
		System.out.println(c+" members are Eligible for bonus");	
	}
public static void main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	Bank b=new Bank();
	ArrayList<Integer> ar=new ArrayList<>();
	for(int i=0;i<10;i++)
	{
		ar.add(sc.nextInt());
	}
	b.m1(ar);
	
	ArrayList<Integer> ar1=new ArrayList<>();
	for(int i=0;i<10;i++)
	{
		ar1.add(sc.nextInt());
	}
	b.m2(ar1);

	ArrayList<Integer> ar2=new ArrayList<>();
	for(int i=0;i<10;i++)
	{
		ar2.add(sc.nextInt());
	}
	b.m3(ar2);
}
}