package org.example.array;

public class LeadersInArray {
    public static void main(String[] args) {
        //int[] arr = {16, 17, 4, 3, 5, 2}; //output: 17, 5, 2
        int[] arr = {14, 15, 8, 9, 5, 2}; //output: 15, 9, 5, 2
        findLeaders(arr);
    }

    private static void findLeaders(int[] arr) {
        int max = Integer.MIN_VALUE;
        System.out.println("Leaders in the array:");
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > max) {
                System.out.print(arr[i] + " ");
                max = arr[i];
            }
        }
    }
}
