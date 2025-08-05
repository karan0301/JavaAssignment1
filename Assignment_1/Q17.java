//Write a program to identify valid and invalid identifiers in Java.

package Assignment_1;

public class Q17 
{
    public static void main(String[] args) 
    {
        //Valid identifiers
        int age = 25;
        int _count = 10;
        int $salary = 5000;
        int number1 = 100;

        
        //Invalid identifiers 
        
        // int 1number = 50;   
        // int class = 5;      
        // int total-amount = 200;  

        System.out.println("Valid identifiers: age, _count, $salary, number1");
        System.out.println("Invalid identifiers would cause compile errors if used.");
    }
}
