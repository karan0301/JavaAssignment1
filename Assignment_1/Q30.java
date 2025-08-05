//Write a program to search for an element in a sorted array using the binary search algorithm.

package Assignment_1;

import java.util.Scanner;

public class Q30 
{

	public static void main(String[] args) 
	{
		 int[] arr = {32, 18, 1, 20, 23, 38, 4};
		 
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter element to search: ");
	        int key = sc.nextInt();

	        int low = 0, high = arr.length - 1, mid;
	        boolean found = false;

	        while (low <= high) 
	        {
	            mid = (low + high) / 2;
	            if (arr[mid] == key) 
	            	
	            	
	            {
	                System.out.println("Element found at index: " + mid);
	                found = true;
	                break;
	            } 
	            
	            else if (arr[mid] < key) 
	            {
	                low = mid + 1;
	            } 
	            
	            else 
	            {
	                high = mid - 1;
	            }
	            
	            
	        }
	        

	        if (!found)
	            System.out.println("Element not found.");
	        
	        

	        sc.close();

	}

}
