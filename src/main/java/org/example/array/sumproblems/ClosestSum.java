package org.example.array.sumproblems;

import java.util.Arrays;

//close to target sum
//3 pointer approach
public class ClosestSum {
    public static void main(String[] args) {
        int[] arr = {-1, 2, 1, -4};
        int target = 1;
        int closestSum = findClosestSum(arr, target);
        System.out.println("Closest sum to " + target + ": " + closestSum);
    }

    private static int findClosestSum(int[] arr, int target) {
        int n = arr.length;
        Arrays.sort(arr);
        int closestSum = Integer.MAX_VALUE;

        for(int i = 0 ; i < n-2 ; i++){
            int left = i + 1;
            int right = n - 1;

            while (left < right){
                int sum = arr[i] + arr[left] + arr[right];

                if(Math.abs(target - sum) < Math.abs(target - closestSum)){
                    closestSum = sum;
                }

                if(sum < target){
                    left++;
                }else {
                    right --;
                }
            }

        }
        return closestSum;
    }
}
