package org.example.dp;

import java.util.HashMap;

public class LargestSubArrayWithEqualNumberOfZeroAndOne {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 0, 1, 1};
        int maxLength = findLargestSubArrayBruteForce(arr);
        System.out.println("Length of the largest subarray with equal number of 0s and 1s: " + maxLength);
        int maxLength1 = findLargestSubArray(arr);
        System.out.println("Length of the largest subarray with equal number of 0s and 1s: " + maxLength1);
    }

    private static int findLargestSubArrayBruteForce(int[] arr) {
        int maxLen = 0;
        for(int i = 0 ; i < arr.length ; i++){
            int zeroCount = 0, oneCount = 0;
            for(int j = i ; j < arr.length ; j++){
                if(arr[j] == 0){
                    zeroCount++;
                } else {
                    oneCount++;
                }
                if(zeroCount == oneCount) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }
        return maxLen;
    }

    private static int findLargestSubArray(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int maxLen = 0;
        map.put(0 , -1); // To handle the case when the subarray starts from index 0
        int sum = 0;

        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + (arr[i] == 0 ? -1 : 1); // Treat 0 as -1 and 1 as +1

            if(map.containsKey(sum)){
                maxLen = Math.max(maxLen, i - map.get(sum));
            }
            map.putIfAbsent(sum, i); // Store the first occurrence of the sum
        }

        return maxLen;
    }
}
