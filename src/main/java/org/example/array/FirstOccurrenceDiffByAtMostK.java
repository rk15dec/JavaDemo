package org.example.array;

public class FirstOccurrenceDiffByAtMostK {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int target = 10;
        int k = 2;
        int index = findFirstOccurrenceDiffByAtMostK(arr, target, k);
        if (index != -1) {
            System.out.println("First occurrence of " + target + " is at index: " + index);
        } else {
            System.out.println(target + " not found in the array.");
        }
    }

    private static int findFirstOccurrenceDiffByAtMostK(int[] arr, int target, int k) {

        if(arr.length == 0){
            return -1;
        }

        int start = 0;
        while (start < arr.length){
            if(arr[start] == target){
                return start;
            }

            int diff = Math.abs(arr[start] - target);
            diff = Math.max(diff, 1); // Ensure at least one step is taken to avoid infinite loop
            start = start + diff;
        }
        return -1;
    }
}
