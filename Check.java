import java.util.Scanner;
class Check
{
	static void m1(int a)
	{
	Scanner sc = new Scanner(System.in);
	int sum=0;
	while(a>0)
	{
		sum = sum+a;
		a = sc.nextInt();
		if(a==0 || a==7 || a==5)
		{

		break;
		}
	}
	System.out.print(sum);
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		m1(a);
	}
}