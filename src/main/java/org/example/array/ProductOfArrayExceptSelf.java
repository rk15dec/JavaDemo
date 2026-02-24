package org.example.array;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        productExceptSelf_1(arr, arr.length);
        productExceptSelf(arr, arr.length);
    }

    //Time Complexity : O(n) and space complexity : O(n)
    private static void productExceptSelf(int[] arr, int length) {
        int[] p = new int[length];
        int prod = 1;

        for(int i = 0 ; i < length ; i++){
            prod = prod * arr[i];
        }

        for(int i = 0 ; i < length ; i++){
            p[i] = prod/arr[i];
        }

        System.out.println(Arrays.toString(p));
    }

    /*
    Second way to solve this problem without using division operator
    Time complexity : O(n) and space complexity : O(n)
    In this approach we will create two arrays left and right to store the product of elements to the left and right of each index respectively. Then we will multiply the corresponding elements of left and right arrays to get the final result.
    This approach is more efficient than the first one as it does not use division operator and also handles the case when there are zeros in the input array.
    For example, if the input array is [1, 2, 0, 4], the output will be [0, 0, 8, 0] as the product of all elements except the one at index 2 (which is zero) will be zero.
    Example, if the input array is [1, 2, 3, 4], the output will be [24, 12, 8, 6] as the product of all elements except the one at index 0 (which is 1) will be 24, the product of all elements except the one at index 1 (which is 2) will be 12, the product of all elements except the one at index 2 (which is 3) will be 8 and the product of all elements except the one at index 3 (which is 4) will be 6.
    */
    private static void productExceptSelf_1(int[] arr, int length){
        int[] left = new int[length];
        int[] right = new int[length];
        int[] prod = new int[length];

        left[0] = 1;
        for(int i = 1 ; i < length ; i++){
            left[i] = left[i-1] * arr[i-1];
        }

        right[length - 1] = 1;
        for(int j = length - 2 ; j >= 0 ; j--){
            right[j] = right[j+1] * arr[j+1];
        }

        for(int i = 0 ; i < length ; i++){
            prod[i] = left[i] * right[i];
        }

        System.out.println(Arrays.toString(prod));
    }
}
