import java.util.Scanner;
class Ab
{
	int a=10;
	int b=20;
}
class Demo extends Ab
{
	int a=10;
	int b=20;
	void m1(){
		System.out.println(super.a);
		System.out.println(super.b);
		System.out.println(this.a);
		System.out.println(this.b);
}
}
class B extends Demo
{
	int a=100;
	int b=200;
	void m2(){
	System.out.println(super.a);
	System.out.println(super.a);
}
}
class C extends B
{
}
class main{
	public static void main(String[] args){
	C c=new C();
	c.m1();
	c.m2();
	}
}
	