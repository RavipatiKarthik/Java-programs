/*2) Problem Statement : Reverse an Array

Problem: Reverse the elements of the given array.
Example:
          Input: [1, 2, 3, 4]
          Output: [4, 3, 2, 1]


import java.util.Scanner;
class ReverseArray
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=n-1;i>=0;i--)
		{
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		{
			System.out.print(arr[i]+",");
		}
	}
}*/

import java.util.*;
class ReverseArray
{
    static void printArray(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(i == arr.length - 1)
	    {
                System.out.print(arr[i]);
	    }
            else
	    {
                System.out.print(arr[i] + ",");
	    }
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = n - 1; i >= 0; i--)
        {
            arr[i] = sc.nextInt();
        }
       System.out.println(Arrays.toString(arr));
    }
}