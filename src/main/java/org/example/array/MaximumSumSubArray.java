package org.example.array;

//Kadane’s Algorithm

public class MaximumSumSubArray {
    public static void main(String[] args) {

        //int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        int[] arr = {5,-4,-2,6,-1};
        int maxSum = findMaxSubArray(arr);
        System.out.println("Maximum subarray sum: " + maxSum);
    }

    private static int findMaxSubArray(int[] arr) {

        int max = Integer.MIN_VALUE;
        int sum = 0;

        for(int i = 0 ; i < arr.length ; i++ ){
            sum = sum + arr[i];
            max = Math.max(max, sum);
            if(sum < 0){
                sum = 0;
            }
        }
        return max;
    }
}
