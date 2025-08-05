package Assignment_1;

import java.util.Arrays;

public class Q31 {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 4, 5, 7, 8};
        Arrays.sort(arr);
        int n = arr.length;

        System.out.print("Array without duplicates: ");
        System.out.print(arr[0] + " ");

        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[i - 1]) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
