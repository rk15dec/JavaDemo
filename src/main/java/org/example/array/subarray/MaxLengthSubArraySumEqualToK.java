package org.example.array.subarray;

import java.util.HashMap;

public class MaxLengthSubArraySumEqualToK {
    public static void main(String[] args) {
        int[] arr = {1, -1, 5, -2, 3}; int k = 3; //output 4
        int maxLength = findMaxLengthSubArraySumEqualToK(arr, k);
        System.out.println("Maximum length of subarray with sum equal to " + k + ": " + maxLength);
    }

    private static int findMaxLengthSubArraySumEqualToK(int[] arr, int k) {
        int maxLen = Integer.MIN_VALUE;
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); // To handle the case when sum equals k at index 0

        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];

            if(map.containsKey(sum - k)){
                int idx = map.get(sum - k);
                maxLen = Math.max(maxLen, i - idx);
            }

            // Store first occurrence only
            map.putIfAbsent(sum, i);

        }
        return maxLen;
    }
}
