package org.example.array.subarray;

import java.util.HashMap;
import java.util.Map;

public class FindSubArraySumEqualtoK {
    public static void main(String[] args) {
        //int[] arr = {1, 2, 3, 4, 5}; int k = 9; // Subarray [2, 3, 4] has sum 9
        int[] arr = {1, 2, 3, 7, 5}; int k = 12; // Subarray [2, 3, 7] has sum 12
        findSubArraySumEqualToK(arr, k);
    }

    private static void findSubArraySumEqualToK(int[] arr, int k) {
        if (arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int end = 0;
        int totalSumTillNow = 0;
        Map<Integer, Integer> map = new HashMap<>();

        while (end < arr.length) {
            totalSumTillNow = totalSumTillNow + arr[end];

            if (totalSumTillNow == k) {
                System.out.println("Subarray found from index 0 to " + end);
                return;
            }

            int windowSum = totalSumTillNow - k;
            if (map.containsKey(windowSum)) {
                int start = map.get(windowSum);
                System.out.println("Subarray found from index " + (start + 1) + " to " + end);
                return;
            }
            map.put(totalSumTillNow, end);
            end++;
        }
    }
}
