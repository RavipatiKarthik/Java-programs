import java.util.Scanner;
class CircularQueue
{
	int front=-1;
	int rear=-1;
	int size=5;
	int count=0;
	int[] a=new int[size];
	void insert(int val)
	{
		if(count==size)
		{	
			System.out.println("Queue is full");
			return;
		}
		if(front==-1)
		{
			front=rear=0;
		}
		a[rear]=val;
		rear=(rear+1)%size;
		count++;
		
	}
	void delete()
	{
		if(count==0)
		{	
			System.out.println("Queue is empty");
			return;
		}
		if(front==rear)
		{
			front=rear=-1;
		}
				
		front=(front+1)%size;
		count--;
	}
	void display()
	{
		if(count==0)
		{	
			System.out.println("Queue is empty");
			return;
		}
		int i=front;
		int j=0;
		while(j<count)
		{
			System.out.println(a[i]);
			i=(i+1)%size;
			j++;
		}		
	}
	public static void main(String[] args)
	{
		CircularQueue d=new CircularQueue();
		d.insert(20);
		d.insert(90);
		d.insert(30);
		d.insert(50);
		System.out.println("Initial Queue Elements:");
		d.display();
		d.delete();
		d.delete();
		System.out.println("After 2 Elements deletions");
		d.display();
		d.insert(300);
		d.insert(500);
		System.out.println("After 2 Elements Insertion");
		d.display();
	}
}
	