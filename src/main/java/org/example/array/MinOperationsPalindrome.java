package org.example.array;

public class MinOperationsPalindrome {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4}; //answer is 2
        //int[] arr = {1, 4, 5, 1}; // answer is 1
        //int[] arr = {1, 2, 3, 2, 1}; // answer is 0
        int minOperations = findMinOperationsToPalindrome(arr);
        System.out.println("Minimum operations to make the array a palindrome: " + minOperations);
    }

    private static int findMinOperationsToPalindrome(int[] arr) {
        int ans = 0;
        int i = 0 , j = arr.length - 1;

        while (i<=j){
            if(arr[i] == arr[j]){
                i++;
                j--;
            } else if (arr[i] < arr[j]) {
                i++;
                arr[i] = arr[i] + arr[i-1];
                ans++;
            } else {
                j--;
                arr[j] = arr[j] + arr[j+1];
                ans++;
            }
        }
        return ans;
    }
}
