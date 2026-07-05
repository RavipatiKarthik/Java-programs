import java.util.Scanner;
class Demo
{
int a;
int b;
int c;
int d;
Demo(int a,int b,int c,int d)
{
this.a=a;
this.b=b;
this.c=c;
this.d=d;
}
void m1()
{
System.out.println(a+" "+b+" "+c+" "+d);
}
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
int d=sc.nextInt();
Demo de=new Demo(a,b,c,d);
de.m1();
}
}