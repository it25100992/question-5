class Calculator
{
	public int add(int a,int b)
	{
	return a+b;
	}
	public int multiply(int a,int b)
	{
		return a*b;
	}
	public int square(int a)
	{
		return a*a;
	}
}
public class question5
{
	

	public static void main(String []args)
	{
		
		Calculator cal = new Calculator();
		int part1=cal.multiply(3,4);
		int part2=cal.multiply(5,7);
		int sum1=cal.add(part1,part2);
		int result1=cal.square(sum1);
		System.out.println("Result of (3*4+5*7)² = "+result1);
		
		int sum2=cal.add(4,7);
		int squ1=cal.square(sum2);
		int sum3=cal.add(8,3);
		int squ2=cal.square(sum3);
		int result2=cal.add(squ1,squ2);
		System.out.print("Result of (4+7)²+(8+3)² = "+result2);
	}
}
