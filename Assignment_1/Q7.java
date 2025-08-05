//Write a Java program to showcase the use of this and super keywords.

package Assignment_1;

class person
{
	String name = "Rohit";
	
	void display()
	{
		System.out.println("name is");
	}
}
class realperson extends person
{
	String name;
	
	void Realperson(String name)
	{
		this.name = name;
	}
	
	void details()
	{
		System.out.println("This keyword prints: " + this.name);
		System.out.println("Super keyword prints: " + super.name);
	}
}
public class Q7 
{
	
	public static void main(String[] argv)
	{
		realperson R1 = new realperson();
		
		R1.Realperson("Karan");
		
		R1.details();
	}
}
