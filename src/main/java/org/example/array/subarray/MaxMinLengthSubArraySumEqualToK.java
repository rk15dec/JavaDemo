package org.example.array.subarray;

import java.util.HashMap;

public class MaxMinLengthSubArraySumEqualToK {
    public static void main(String[] args) {
        int[] arr = {1, -1, 5, -2, 3};
        int k = 3;
        findMaxMinLengthSubArray(arr, k);
    }

    private static void findMaxMinLengthSubArray(int[] arr, int k) {
        // min length
        int minLen = Integer.MAX_VALUE, minStart = -1, minEnd = -1;
        // max length
        int maxLen = Integer.MIN_VALUE, maxStart = -1, maxEnd = -1;
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (map.containsKey(sum - k)) {
                int idx = map.get(sum - k);
                int len = i - idx;
                if (len < minLen) {
                    minLen = len;
                    minStart = idx + 1;
                    minEnd = i;
                }
                if (len > maxLen) {
                    maxLen = len;
                    maxStart = idx + 1;
                    maxEnd = i;
                }
            }
            // Only store first occurrence for min, but for max, we want to allow longer subarrays
            map.putIfAbsent(sum, i);
        }
        if (minLen == Integer.MAX_VALUE) {
            System.out.println("No subarray with sum equal to " + k);
        } else {
            System.out.println("Minimum length subarray with sum " + k + ": length = " + minLen + ", start = " + minStart + ", end = " + minEnd);
            System.out.println("Maximum length subarray with sum " + k + ": length = " + maxLen + ", start = " + maxStart + ", end = " + maxEnd);
        }
    }
}
