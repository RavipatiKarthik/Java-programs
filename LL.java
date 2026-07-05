import java.util.Scanner;
class Node 
{
	int data;
	Node next;
	Node(int data)
	{
		this.data=data;
		this.next=null;
	}
	void display()
	{
		Node temp=first;
		while(temp!=null)
		{
			System.out.println(temp.data+" ");
			temp=temp.next;
}
	}
}
class LL
{
	public static void main(String[] args){
		Node first=new Node(10);
		Node second=new Node(20);
		Node third=new Node(30);
		first.display();
		second.display();
		third.display();
	}
}
