//Write a program to demonstrate the immutability of the String class.

package Assignment_1;

public class Q12 
{
	public static void main(String[] args) 
	{
        String str = "Java";

        
        String strModified = str.concat(" Programming");

        System.out.println("Original: " + str);  
        System.out.println("Modified: " + strModified);   
    }
	
}
