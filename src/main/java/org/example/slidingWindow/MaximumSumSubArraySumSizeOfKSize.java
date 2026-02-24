package org.example.slidingWindow;

public class MaximumSumSubArraySumSizeOfKSize {
    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSumSubarray(nums, k)); // Output: 9
    }

    private static int maxSumSubarray(int[] nums, int k) {
        int n = nums.length;
        int ans = Integer.MIN_VALUE;
        int windowSum = 0;
        int windowStart = 0;

        for(int windowEnd = 0 ; windowEnd < n ; windowEnd++){
            windowSum = windowSum + nums[windowEnd];

            if(windowEnd - windowStart + 1 == k){
                ans = Math.max(ans, windowSum);
                windowSum = windowSum - nums[windowStart];
                windowStart++;
            }
        }
        return ans;
    }
}
