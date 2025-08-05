//Demonstrate the concept of constructors in OOP with a program.

package Assignment_1;

interface camera
{
	void click_photo();
}

interface gps
{
	void location();
	
}

class phone implements camera,gps
{
	@Override
	public void click_photo()
	{
		System.out.println("photo is taken");
	}
	
	@Override
	public void location()
	{
		System.out.println("location is extracted");
	}
}
public class Q6 
{
	public static void main(String[] argv)
	{
		phone sony = new phone();
		
		sony.click_photo();
		sony.location();
	}
	
}
