package org.example.array.binarysearch;

public class MinInRotatedSortedArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int result = findMin(arr);
        System.out.println("Minimum element in the rotated sorted array is: " + result);
    }

    private static int findMin(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // If mid element is greater than the rightmost element,
            // the minimum is in the right half
            if (arr[mid] > arr[right]) {
                left = mid + 1;
            } else { // Otherwise, the minimum is in the left half
                right = mid;
            }
        }
        return arr[right];
    }
}
