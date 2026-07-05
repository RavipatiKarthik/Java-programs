import java.util.Scanner;
class Demo
{
	int size;
	int arr[];
	int top=-1;
	

	Demo(int size)
	{
		this.size=size;
		arr=new int[size];	
	}

	int getSize()
	{
		top++;
		return top;		
	} 

	void push(int val)
	{
		if(getSize()==arr.length)
		{
			System.out.print("Stack is FULL");
		}

		else
		{
			arr[top]=val;
		}
	}
	void display()
	{
		if(top==-1)
		{
			System.out.print("Stack is EMPTY");
		}
		else
		{
			for(int i=top;i>=0;i--)
			{
				System.out.println("|"+arr[i]+"|");
				System.out.println(" "+"__");
				
			}
		}
	}
	
	}
class Stack
{
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	int s=sc.nextInt();
	Demo d=new Demo(s);
		for(int i=0;i<s;i++)
		{
			int val=sc.nextInt();
			d.push(val);
		}
	d.display();
	}	

}