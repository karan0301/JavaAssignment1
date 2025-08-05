//Write a program to demonstrate encapsulation in Java.

package Assignment_1;

class student
{
	private String name;
	private int roll_no;
	
	public void setname(String name)
	{
		this.name = name;
	}
	
	public void setroll(int rollno)
	{
		this.roll_no = rollno;
	}
	
	public String getname()
	{
		return name;
	}
	
	public int getroll()
	{
		return roll_no;
	}
	
	
}


public class Q1 
{
	public static void main(String[] argv) 
	{
		student S1 = new student();
		S1.setname("Karan");
		S1.setroll(21);
		
		System.out.println("The name is: " + S1.getname());
		System.out.println("The Roll_no is: " + S1.getroll());
		
		
		
	}
	
}
