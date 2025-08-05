package Assignment_1;

import java.util.Scanner;

public class Q50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        String rev = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            rev += input.charAt(i);
        }

        if (input.equals(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        sc.close();
    }
}
