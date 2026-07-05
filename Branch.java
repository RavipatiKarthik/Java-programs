import java.util.Scanner;
class Branch
{
	static void m1(int ch)
	{
	switch(ch)
	{
		case 1:
			System.out.println("CSE");
			break;
		case 2:
			System.out.println("ECE");
			break;
		case 3:
			System.out.println("IT");
			break;
		case 4:
			System.out.println("CSM");
			break;
		case 5:
			System.out.println("CAI");
			break;
		case 6:
			System.out.println("EEE");
			break;
		case 7:
			System.out.println("CSD");

	}
	 }
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your choice:");
		int ch=sc.nextInt();
		m1(ch);
	}
}