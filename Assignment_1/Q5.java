//Create a class hierarchy for animals that demonstrates polymorphism.

package Assignment_1;

class animals
{
	void make_sound()
	{
		System.out.println("animals make sound");
	}
}

class dog extends animals
{
	@Override
	void make_sound()
	{
		System.out.println("Dog barks");
	}
}

class cat extends animals
{
	@Override
	void make_sound()
	{
		System.out.println("Cat meoww");
	}
}

public class Q5 {
	
	public static void main(String[] argv)
	{
		animals A1 = new animals();
		dog D1 = new dog();
		cat C1 = new cat();
		
		A1.make_sound();
		D1.make_sound();
		C1.make_sound();
		
	}
}
