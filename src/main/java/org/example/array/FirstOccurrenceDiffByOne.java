package org.example.array;

public class FirstOccurrenceDiffByOne {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int target = 5;
        int index = findFirstOccurrenceDiffByOne(arr, target);
        if (index != -1) {
            System.out.println("First occurrence of " + target + " is at index: " + index);
        } else {
            System.out.println(target + " not found in the array.");
        }
    }

    private static int findFirstOccurrenceDiffByOne(int[] arr, int target) {

        if(arr.length == 0){
            return -1;
        }

        int start = 0;

        while (start < arr.length){
            if(arr[start] == target){
                return start;
            }
            int diff = Math.abs(arr[start] - target);
            start = start + diff;
        }
        return -1;
    }
}
