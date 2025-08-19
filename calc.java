import java.util.*;
class calc
{
public int Add()
{
System.out.println("from addition");
int a=10;
int b=200;
int c=a+b;
System.out.println(c);
return 0;
}
public int Sub()
{
System.out.println("from subtraction");
int a=100;
int b=20;
int c=a-b;
System.out.println(c);
return 0;
}
public static void main(String args[])
{
calc s=new calc();
s.Add();
calc t=new calc();
t.Sub();
}
}