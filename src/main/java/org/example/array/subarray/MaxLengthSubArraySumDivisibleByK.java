package org.example.array.subarray;

import java.util.HashMap;

//Longest subarray with sum divisible by k
public class MaxLengthSubArraySumDivisibleByK {
    public static void main(String[] args) {
        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3;
        int maxLength = findMaxLengthSubArraySumDivisibleByK(arr, k);
        System.out.println("Maximum length of subarray with sum divisible by " + k + ": " + maxLength);
    }

    private static int findMaxLengthSubArraySumDivisibleByK(int[] arr, int k) {
        int maxLen = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int rem = 0;
        map.put(0, -1);

        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
            rem = sum % k;

            if(rem < 0){
                rem = rem + k;
            }

            if(map.containsKey(rem)){
                int idx = map.get(rem);
                maxLen = Math.max(maxLen, i - idx);
            }
            // Store first occurrence only
            map.putIfAbsent(rem, i);
        }
        return maxLen;
    }
}
