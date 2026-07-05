class Node
{
	int data;
	Node next;
	Node(int data)
	{
		this.data=data;
		this.next=null;
	}
}
class User
{
	static Node head;
	static void insert(int data)
	{
		Node newNode=new Node(data);
		if(head==null)
		{
			head=newNode;
			return;
		}
	newNode.next=head;
	head=newNode;
	}
	static void display()
	{
		Node temp=head;
                if(head==null)
		{
			System.out.println("linked list is empty");
		}
		while(temp!=null)
		{
			System.out.print(temp.data+"-->");
			temp=temp.next;
			
			
		}
	}
	/*Staitc void last(int data)
	{
		Node newNode=new Node();
		if(head==null)
		{
			head=newNode();
			return;
		}*/	
	static void insertAt(int pos)
	{
		if(pos==1)
		{
			newNode.next=temp;
			head=newNode;
			return;
		}
		Node temp=head;
		for(int i=0;i<pos-1;i++)
		{
			temp=temp.next;
		}
		newNode.next=temp.next;
		temp.next=newNode;
	}	
public static void main(String[] args)
{
	insert(100);
	insert(10);
	insert(1);
	insert(1000);
	insert(0);

	display();
}
}

		