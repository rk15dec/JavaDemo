package org.example.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class KthElement {
    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;
        findKthSmallestAndLargest(arr, k);
        findKthSmallestAndLargestUsingPQ(arr, k);
    }

    //Time complexity: O(n log n) due to sorting
    private static void findKthSmallestAndLargest(int[] arr, int k) {
        if (arr == null || arr.length < k) {
            System.out.println("Array is empty or k is out of bounds.");
            return;
        }

        // Sort the array
        Arrays.sort(arr);

        int kthSmallest = arr[k - 1];
        int kthLargest = arr[arr.length - k];

        System.out.println("Kth Smallest: " + kthSmallest);
        System.out.println("Kth Largest: " + kthLargest);

    }

    private static void findKthSmallestAndLargestUsingPQ(int[] arr, int k) {
        if (arr == null || arr.length < k) {
            System.out.println("Array is empty or k is out of bounds.");
            return;
        }

        // Max Heap for Kth Smallest
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        // Min Heap for Kth Largest
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : arr) {

            // For Kth Smallest
            maxHeap.add(num);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }

            // For Kth Largest
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        System.out.println("Kth Smallest: " + maxHeap.peek());
        System.out.println("Kth Largest: " + minHeap.peek());
    }
}
