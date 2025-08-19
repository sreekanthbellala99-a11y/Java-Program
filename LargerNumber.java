import java.util.Scanner;
class LargerNumber
{
public static void main(String[] args)
scanner sc=new Scanner(System.in);
Systemout.println("enter the values:");
System.out.println("enter a value:");
int a=sc.nextInt();
System.out.println("enter b value:");
int b=sc.nextInt();
Sytem.out.println("enter c value:");
int c=sc.nextInt();
if(a>b && a>c)
{
sytem.out.println(a+"a is larger");
}
else if(b>a && b>c)
{
System.out.println(b+"b is larger");
}
else
{
System.out.println(c+"c is larger");
}
}