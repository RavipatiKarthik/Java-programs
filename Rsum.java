import java.util.Scanner;
class Rsum
{
	static int sum(int n)
	{
		if(n<=0){
		return 0;
		}
		return n+sum(n-1);
	}
public static void main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter n value: ");
	int n=sc.nextInt();
	int result=sum(n);
	System.out.print(result);
}
}
	
			