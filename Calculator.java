public class Calculator
{
    public int add(nt a,int b)
    {
 int c=a+b;
return c;
} 
public int square(int x)
{
int z=x*x;
return z;
}

public static void main(string args[])
{
Calculator cal = new Calculator();
system.out.println("The sum of two number is "+(cal.add(2,3)));
System.out.println("The square of the number is "+(cal.square(4));
}
}

