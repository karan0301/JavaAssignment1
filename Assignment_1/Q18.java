//Write a program to find the largest and smallest numbers in an array.

package Assignment_1;

public class Q18 
{
	
	public static void main(String[] args) 
	{
        int[] num = {5, 2, 9, 1, 7, 6, 11};

        int max = num[0];
        int min = num[0];

      
        for (int i = 1; i < num.length; i++) 
        {
            if (num[i] > max)
                max = num[i];
            if (num[i] < min)
                min = num[i];
        }

        System.out.println("Largest number: " + max);
        System.out.println("Smallest number: " + min);
    }
}
