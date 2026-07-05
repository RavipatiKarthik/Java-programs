//3. Find Duplicate element

import java.util.*;
class Dup
{
	int m1(int n,int[] arr)
	{
		Arrays.sort(arr);
		for(int i=0;i<n-1;i++)
		{
			if(arr[i]==arr[i+1])
			{
				return arr[i];//System.out.print(arr[i]+" is Duplicate element");
			}
		}
		return -1;
	}
	
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		Dup de=new Dup();
		de.m1(n,arr);
		System.out.print(arr[i]+" is Duplicate element");

	}
}