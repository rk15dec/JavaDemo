package org.example.array;

import java.util.Arrays;

public class ChocolateDistribution {
    public static void main(String[] args) {
        int[] arr = {7, 3, 2, 4, 9, 12}; //chocolates
        int n = arr.length;
        int m = 3; // Number of students
        int minDifference = findMinDifference(arr, n, m);
        System.out.println("Minimum difference between the maximum and minimum chocolates: " + minDifference);
    }

    private static int findMinDifference(int[] arr, int n, int m) {
        if (m == 0 || n == 0) {
            return 0;
        }
        if (n < m) {
            return -1; // Not enough chocolates for all students
        }

        Arrays.sort(arr);
        int min_diff = Integer.MAX_VALUE;

        for (int i = 0; i <= n - m; i++) {
            int difference = arr[i + m - 1] - arr[i];
            min_diff = Math.min(min_diff, difference);
        }

        return min_diff;
    }
}
