//Create a program to sort an array using the bubble sort algorithm.

package Assignment_1;

public class Q28 
{
	 public static void main(String[] args)
	 {
	        int[] arr = {9, 100, 114, 37, 24};
	        int n = arr.length;

	     
	        for (int i = 0; i < n - 1; i++) 
	        {
	            for (int j = 0; j < n - 1 - i; j++) 
	            {
	                if (arr[j] > arr[j + 1]) 
	                {
	                    
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }
	        }

	        
	        System.out.print("Sorted Array: ");
	        for (int val : arr) {
	            System.out.print(val + " ");
	        }
	    }
	
}
