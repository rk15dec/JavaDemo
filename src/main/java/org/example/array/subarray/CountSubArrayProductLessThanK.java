package org.example.array.subarray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountSubArrayProductLessThanK {
    public static void main(String[] args) {
        int[] nums = {10, 5, 2, 6};
        int k = 100;
        int count = countSubArrayProductLessThanK(nums, k);
        System.out.println("Count of subarrays with product less than " + k + ": " + count);
        printSubArrayProductLessThanK(nums, k);
    }

    private static int countSubArrayProductLessThanK(int[] nums, int k) {
        if(k <= 1) return 0; // Since all elements are positive, product will never be less than 1
        int prod = 1;
        int result = 0;
        int left = 0;
        int right = 0;

        while (right < nums.length){
            prod = prod * nums[right];

            while(prod >= k){
                prod = prod / nums[left];
                left++;
            }

            result = result + (right - left + 1); // All subarrays ending at right and starting from left to right are valid
            right++;
        }

        return result;
    }

    private static void printSubArrayProductLessThanK(int[] nums, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        int prod = 1;
        int left = 0;
        int right = 0;

        while (right < nums.length){
            prod = prod * nums[right];

            while(prod >= k){
                prod = prod / nums[left];
                left++;
            }
            // Add all subarrays ending at right and starting from left to right to the answer list
            for(int i = right ; i >= left ; i--){
                List<Integer> subArray = new ArrayList<>();
                for(int j = i ; j <= right ; j++){
                    subArray.add(nums[j]);
                }
                ans.add(subArray);
            }
            right++;
        }
        System.out.println(Arrays.toString(ans.toArray()));
    }
}