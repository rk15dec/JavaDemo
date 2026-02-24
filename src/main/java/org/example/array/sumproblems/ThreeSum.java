package org.example.array.sumproblems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum {
    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        int target = 0;
        findThreeSum(arr, target);
    }

    private static void findThreeSum(int[] nums, int target) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(nums);

        for(int i = 0 ; i < nums.length-2 ; i++){
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right){
                int sum = nums[i] + nums[left] + nums[right];

                if(sum == target){
                    ans.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                }else if(sum < target){
                    left++;
                }else {
                    right --;
                }
            }
        }
        System.out.println(ans);
    }
}
