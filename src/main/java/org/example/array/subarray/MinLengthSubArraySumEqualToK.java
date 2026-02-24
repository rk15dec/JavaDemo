package org.example.array.subarray;

import java.util.HashMap;

public class MinLengthSubArraySumEqualToK {
    public static void main(String[] args) {
        int[] arr = {1, -1, 5, -2, 3}; int k = 3;
        int maxLength = findMinLengthSubArraySumEqualToK(arr, k);
        System.out.println("Maximum length of subarray with sum equal to " + k + ": " + maxLength);
    }

    private static int findMinLengthSubArraySumEqualToK(int[] arr, int k) {

        int minLen = Integer.MAX_VALUE;
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); // To handle the case when sum equals k at index 0

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];

            if (map.containsKey(sum - k)) {
                int idx = map.get(sum - k);
                int len = i - idx;
                minLen = Math.min(minLen, len);
            }

            // Store first occurrence only
            map.putIfAbsent(sum, i);

        }

        return minLen;
    }
}
