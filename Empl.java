import java.util.Scanner;
import java.util.ArrayList;
class Empl
{
	int id;
	String name;
	int sal;
	int exp;
	Empl(int id,String name, int sal, int exp)
	{
		this.id=id;
		this.name=name;
		this.sal=sal;
		this.exp=exp;
	}
	void m1()
	{
		System.out.println("id:"+id);
		System.out.println("Name:"+name);
		System.out.println("Salary:"+sal);
		System.out.println("Experience:"+exp);
	}

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int i=sc.nextInt();
		String nam=sc.next();
		int sa=sc.nextInt();
		int ex=sc.nextInt();
		Empl e=new Empl(i,nam,sa,ex);
		ArrayList<Empl> ar=new ArrayList<>();
		ar.add(e);
		for(Empl s:ar){
		s.m1();
		}
	}
}
		