package org.example.array.sumproblems;

public class CountTripletsWithSUmSmallerThanTarget {
    public static void main(String[] args) {
        int[] arr = {-2, 0, 1, 3};
        int target = 2;
        int count = countTriplets(arr, target);
        System.out.println("Number of triplets with sum smaller than " + target + ": " + count);
    }

    private static int countTriplets(int[] arr, int target) {
        int count = 0;
        int n = arr.length;
        for(int i = 0 ; i < n-2 ; i++){
            int left = i + 1;
            int right = n - 1;

            while (left < right){
                int sum = arr[i] + arr[left] + arr[right];

                if(sum < target){
                    count = count + (right - left);
                    left++;
                }else {
                    right --;
                }
            }
        }
        return count;
    }
}
