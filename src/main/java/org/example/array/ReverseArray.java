package org.example.array;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {

        int[] arr = {12, 45, 7, 89, 23, 56};
        System.out.print("Before Reversed array: "+ Arrays.toString(arr));
        System.out.println();
        reverseArray(arr);
    }

    private static void reverseArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Swap elements at left and right indices
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            // Move towards the middle
            left++;
            right--;
        }

        // Print the reversed array
        System.out.print("After Reversed array: "+ Arrays.toString(arr));
        System.out.println();
    }
}
