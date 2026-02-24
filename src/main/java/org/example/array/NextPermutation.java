package org.example.array;

import java.util.Arrays;

public class NextPermutation {
    public static void main(String[] args) {
        int[] nums = {1, 5, 8, 4, 7, 6, 5, 3, 1};
        nextPermutation(nums);
        System.out.println(Arrays.toString(nums));// Output: [1, 5, 8, 5, 1, 3, 4, 6, 7]
    }

    private static void nextPermutation(int[] nums) {
        int n = nums.length;
        int k = n - 2;

        for(int i = n-1 ; i > 0 ; i--){
            if(nums[i] <= nums[i-1]) {
                k--;
            } else{
                break;
            }
        }
         if(k==-1){
             reverse(nums, 0, n-1);
             return;
         }

         for (int i = n-1; i > k; i--) {
             if(nums[i] > nums[k]){
                 int temp = nums[i];
                 nums[i] = nums[k];
                 nums[k] = temp;
                 break;
             }
         }

         reverse(nums , k+1 , n-1);
    }

    private static void reverse(int[] nums, int start, int end) {
        while(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
