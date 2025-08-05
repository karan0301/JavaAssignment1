//Explain and implement the concept of access modifiers in Java.

package Assignment_1;

class bank
{
	public String name = "rohit";
	protected int id = 1;
	private int balance = 5000;
	
	
	void showDetails()
	{
		System.out.println("Public name is: " + name);
		System.out.println("Protected id is: " + id);
		System.out.println("Private balance is: " + balance);
	}
}

public class Q9 
{
	
	public static void main(String[] argv)
	{
		bank B1 = new bank();
		
		B1.showDetails();
		
		System.out.println("Public name is accessed outside the class : " + B1.name);
		System.out.println("Protected id is accessed outside the class: " + B1.id);
		//System.out.println("Private balance is accessed outside the class: " + B1.balance);
		//THE BALANCE WILL NOT BE VISIBLE AS ITS PRIVATE
		
	}
}
