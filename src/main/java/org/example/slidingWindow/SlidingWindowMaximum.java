package org.example.slidingWindow;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {
    public static void main(String[] args) {
        int[] nums = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        System.out.println(Arrays.toString(maxSlidingWindow(nums, k)));
        // Output: [3,3,5,5,6,7]
    }

    private static int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length -k + 1];
        Deque<Integer> q = new ArrayDeque<>();
        int index = 0;

        for(int i = 0 ; i < nums.length ; i++){

            //Remove indices outside the window
            if(!q.isEmpty() && q.peek() == i - k){
                q.poll();
            }

            while (!q.isEmpty() && nums[q.peekLast()] <= nums[i]){
                q.pollLast();
            }

            q.offer(i);
            if(i >= k-1){
                ans[index++] = nums[q.peek()];
            }
        }
        return ans;
    }
}
