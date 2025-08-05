//Write a program to calculate the factorial of a given number using recursion.

package Assignment_1;

import java.util.Scanner;

public class Q21 
{
	static long factorial(int num)
	{
		if(num == 0 || num == 1)
		{
			return 1;
		}
		return num*factorial(num-1);
	}
	
	public static void main(String[] args) 
	{
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter a number: ");
			int num = sc.nextInt();
			
			if(num<=0)
			{
				System.out.println("the Factorial does not exist");
			}
			else
			{
				System.out.println("the Factorial of " + num +" is " + factorial(num));
			}
				
			sc.close();	
			
	}

}
