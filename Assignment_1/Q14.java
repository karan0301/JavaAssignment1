//Implement a program to demonstrate the use of if-else, switch, and for loops

package Assignment_1;

import java.util.Scanner;

public class Q14 
{
	public static void main(String[] argv)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Age:");
		int a = sc.nextInt();
		
		if(a>18)
		{
			System.out.println("The person is eligible to vote");
		}
		else
		{
			System.out.println("The person is not eligible to vote");
		}
		
		
		System.out.println("Enter a day number(1-7):");
		int day = sc.nextInt();
		
		switch(day)
		{
			case 1: System.out.println("The day is Monday");
			break;
			
			case 2: System.out.println("The day is Tuesday");
			break;
			
			case 3: System.out.println("The day is Wednesday");
			break;
			
			case 4: System.out.println("The day is Thursday");
			break;
			
			case 5: System.out.println("The day is Friday");
			break;
			
			case 6: System.out.println("The day is Saturday");
			break;
			
			case 7: System.out.println("The day is Sunday");
			break;
		
		}
		
		System.out.println("Enter a number upto which you want to print Hello World");
		int num = sc.nextInt();
		
		for(int i =0 ; i<=num ; i++)
		{
			System.out.println("Hello World");
		}
		
		
		sc.close();
	}
}

