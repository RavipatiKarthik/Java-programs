import java.util.Scanner;
class Node 
{
    	int data;
	Node left, right;
   	static Node root;  

   	Node(int data) {
        this.data = data;
        left = right = null;
   	}

    	void m1() {
        root = new Node(15);
        root.left = new Node(40);
        root.right = new Node(30);
        root.left.left = new Node(45);
        root.right.left = new Node(35);
    	}
    	

    	public static void main(String[] args) 
	{
        	Node n = new Node(0);
        	n.m1();
    	}
}
	