package org.example.array;

public class FinMinMaxInAnArray {
    public static void main(String[] args) {

        int[] arr = {12, 45, 7, 89, 23, 56};
        findMinMax(arr);
    }

    private static void findMinMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            min = Math.min(min, arr[i]);
            max = Math.max(max, arr[i]);
        }

        System.out.println("Minimum value in the array: " + min);
        System.out.println("Maximum value in the array: " + max);
    }
}
