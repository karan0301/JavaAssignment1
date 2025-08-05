//Demonstrate the concept of constructors in OOP with a program

package Assignment_1;

class studentinfo
{
	String name;
	int id;

	void details(String name, int id)
	{
		this.id = id;
		this.name = name;
	}
	
	void printdetails()
	{
		System.out.println("The student name is: " + this.name);
		System.out.println("The student id is: " + this.id);
	}
}

public class Q8 
{
	public static void main(String[] argv)
	{
		studentinfo S1 = new studentinfo();
		
		S1.name = "karan";
		S1.id = 1;
		
		studentinfo S2 = new studentinfo();
		
		S2.id = 2;
		S2.name = "Rohit";
		
		S1.printdetails();
		S2.printdetails();
	}
}	
