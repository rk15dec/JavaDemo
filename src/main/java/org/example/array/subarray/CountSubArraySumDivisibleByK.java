package org.example.array.subarray;

import java.util.HashMap;

public class CountSubArraySumDivisibleByK {
    public static void main(String[] args) {
        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3;
        int count = countSubArraySumDivisbleBy(arr, k);
        System.out.println("Count of subarrays with sum divisible by " + k + ": " + count);
    }

    private static int countSubArraySumDivisbleBy(int[] arr, int k) {
        int count = 0;
        int sum = 0;
        int rem = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
            rem = sum % k;

            if(rem < 0){
                rem = rem + k;
            }

            if(map.containsKey(rem)){
                count = count + map.get(rem);
            }
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        return count;
    }
}
