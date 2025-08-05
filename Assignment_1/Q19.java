//Write a program to check if a given number is odd or even.

package Assignment_1;
import java.util.Scanner;

public class Q19 
{
	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number % 2 == 0)
            System.out.println(number + " is Even");
        else
            System.out.println(number + " is Odd");

        sc.close();
	}	
	
}
