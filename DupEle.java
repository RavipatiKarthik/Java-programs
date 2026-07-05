3. Find duplicate element

import java.util.Scanner;
class Dup
{
	void m1(int n,int[] arr)
	{
		for(int i=0;i<n-1;i++)
		{
			if(arr[i]==arr[i+1])
			{
				System.out.print(arr[i]+"is Duplicate element");
				return;
			}
		}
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
		DupEle de=new DupEle();
	}
}