import java.util.Scanner;
class Queue
{
	int front=-1;
	int rear=-1;
	int size=5;
	int[] q=new int[size];
	void insert(int val)
	{
		if(rear==size)
		{
			System.out.println("Queue is full");
			return;
		}
		if(front==rear)
		{
			front=rear=0;
		}
		q[rear]=val;
		rear++;
		
	}
	void delete(int v)
	{
		if(front==rear)
		{
			System.out.println("Queue is empty");
			return;
		}
		front++;
		if(front==rear)
		{
			front=rear=-1;
		}
	}
	void display()
	{
		if(front==rear)
		{
			System.out.println("Queue is empty");
			return;
		}
		for(int i=front;i<rear;i++)
		{
			System.out.println(q[i]+" ");
		}
	}
	public static void main(String[] args)
	{
		Queue d=new Queue();
		d.insert(20);
		d.insert(90);
		d.insert(30);
		d.insert(50);
		d.delete(20);
		d.display();
	}
}
		
		