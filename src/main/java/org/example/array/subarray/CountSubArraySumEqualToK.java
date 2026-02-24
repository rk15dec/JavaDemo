package org.example.array.subarray;

import java.util.HashMap;
import java.util.HashSet;

public class CountSubArraySumEqualToK {
    public static void main(String[] args) {

        //int[] arr = {1, 1, 1}; int k = 2; //output 2
        int[] arr = {1, 2, 3}; int k = 3; // output 2
        int count = countSubArraySumEqualToK(arr, k);
        System.out.println("Count of subarrays with sum equal to " + k + ": " + count);
    }

    private static int countSubArraySumEqualToK(int[] arr, int k) {
        int count = 0;
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // To handle the case when sum equals k at

        for(int i = 0  ; i < arr.length ; i++){
            sum = sum + arr[i];
            if(map.containsKey(sum - k)){
                count = count + map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
