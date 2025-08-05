//Create a program showing the use of inheritance and polymorphism.

package Assignment_1;

class vehicle
{
	void start()
	{
		System.out.println("Vehicle is starting");
	}
}

class car extends vehicle
{
	@Override
	void start()
	{
		System.out.println("Car starts with key");
	}
}

class bike extends vehicle
{
	@Override
	void start()
	{
		System.out.println("Bike starts with kick");
	}
	
}

public class Q2 
{
	public static void main(String[] args)
	{
		vehicle V1;
		
		V1 = new car();
		V1.start();
		
		V1 = new bike();
		V1.start();
		
	}
}
