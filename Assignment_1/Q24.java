//Write a program to check if a number is prime using a while loop.	

package Assignment_1;

import java.util.Scanner;

class issPrime
{
	int num;
	
	void checkIsprime()
	{
		if (num <= 1)
		{
			System.out.println("The number is not prime");
			return;
		}

		int i = 2;
		boolean isPrime = true;

		while (i <= num / 2)
		{
			if (num % i == 0)
			{
				isPrime = false;
				break;
			}
			i++;
		}

		if (isPrime)
			System.out.println("The number is prime");
		else
			System.out.println("The number is not prime");
	}
}

public class Q24 
{
	public static void main(String[] argv)
	{
		Scanner sc = new Scanner(System.in);
		issPrime N1 = new issPrime();
		
		System.out.println("Enter a number");
		int a = sc.nextInt();
		N1.num = a;
		
		N1.checkIsprime();
		
		sc.close();
		
	}
	
	
	
}
