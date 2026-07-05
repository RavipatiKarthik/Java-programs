//1. Remove duplicate elements from a sorted array


import java.util.*;
class Duplicate
{
	void m1(int[] arr,int n)
	{
		Arrays.sort(arr);
		for(int i=0;i<n-1;i++)
		{
			if(arr[i]!=arr[i+1])
			{
				System.out.print(arr[i]+" ");
			}
		}
		System.out.print(arr[arr.length-1]);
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
		Duplicate d=new Duplicate();
		d.m1(arr,n);
	}
}

