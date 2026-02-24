package org.example.array.sumproblems;

import java.util.HashMap;

public class PairSumCount {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1};
        int target = 2;
        int count = countPairs(nums, target);
        System.out.println("Number of pairs with sum " + target + ": " + count);
    }

    private static int countPairs(int[] nums, int target) {

        HashMap<Integer,Integer> map = new HashMap<>();
        int ans = 0;

        for(int i = 0 ; i < nums.length ; i++){
           int complement = target - nums[i];
           if(map.containsKey(complement)){
               ans = ans + map.get(complement);
           }
           map.put(nums[i] , map.getOrDefault(nums[i], 0) + 1);
        }

        return ans;
    }
}
