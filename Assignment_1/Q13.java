//Write a program to declare variables of all primitive data types in Java and print their default values.

package Assignment_1;

class datatypes
{
	 byte b;
	 short s;
	 int i;
	 long l;
	 float f;
	 double d;
	 char c;
	 boolean bool;
	 
	 void printdefault()
	 {
		  System.out.println("byte: " + b);
	        System.out.println("short: " + s);
	        System.out.println("int: " + i);
	        System.out.println("long: " + l);
	        System.out.println("float: " + f);
	        System.out.println("double: " + d);
	        System.out.println("char: [" + c + "]");
	        System.out.println("boolean: " + bool);
	 }
}

public class Q13 
{
	public static void main(String[] args) 
	{
        datatypes pd = new datatypes();
        pd.printdefault();
    }
}
