//Write a program to demonstrate a 2D array and print its elements.

package Assignment_1;

public class Q29 {

	public static void main(String[] args) 
	{
		 int[][] matrix = 
			 	{
		            {11, 22, 33},
		            {44, 55, 66}
		        };

		        System.out.println("2D Array Elements:");
		        
		        
		        for (int i = 0; i < matrix.length; i++) 
		        {
		            for (int j = 0; j < matrix[0].length; j++) 
		            {
		                System.out.print(matrix[i][j] + " ");
		            }
		            System.out.println();
		        }

	}

}
