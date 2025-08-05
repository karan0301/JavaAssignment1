//Write a program to find the sum of all elements in an array.

package Assignment_1;

public class Q25 {

	public static void main(String[] args) 
	{
		
		int[] arr = {10, 20, 30, 40, 50};
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("Sum of array elements: " + sum);
	}

}
