package Assignment_1;

class calculator
{
	int add(int a, int b)
	{
		return a+b;
	}
	
	
	int add(int a, int b, int c)
	{
		return a+b+c;
	}
}

class ADVcalculator extends calculator
{
	@Override
	int add(int a, int b)
	{
		System.out.println("ADVcalculator is running");
		return a+b*2;
	}
}

public class Q4 {
	
	public static void main(String[] argc)
	{
		
		calculator c1 = new calculator();
		System.out.println("the sum of 2 and 3 is: " + c1.add(3, 2));
		System.out.println("the sum of 2,3 and 4 is: " + c1.add(3,2,4));
		
		ADVcalculator c2 = new ADVcalculator();
		System.out.println("this is advcalculator that gives 2+3*2: " + c2.add(2,3));
		
				
	}

}
