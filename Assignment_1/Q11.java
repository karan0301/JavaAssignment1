//Write a program that uses Java's StringBuilder for efficient string operations.

package Assignment_1;

public class Q11 
{
	public static void main(String[] argv)
	{
		
		StringBuilder str = new StringBuilder("Hello");
		
		str.append(" karan");
		System.out.println(str);
		
		str.insert(5,",");
		
		System.out.println(str);
		
		
	}
}
