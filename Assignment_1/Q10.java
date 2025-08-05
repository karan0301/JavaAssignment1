//Show an example of the final keyword for variables, methods, and classes.

package Assignment_1;

final class Bike
{
	final int speed = 120;
	
	final void showSpeed()
	{
		System.out.println("The speed of Bike is:" + speed + "km/h");
	}
}

public class Q10 
{
	public static void main(String[] argv)
	{
		
		Bike c1 = new Bike();
		c1.showSpeed();
		
		
	
	}	
}
