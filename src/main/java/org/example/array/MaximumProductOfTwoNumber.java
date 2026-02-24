package org.example.array;

public class MaximumProductOfTwoNumber {
    public static void main(String[] args) {

        int[] arr = {5, -4, -2, 6, -1};
        int maxProduct = findMaxProduct(arr);
        System.out.println("Maximum product of two numbers: " + maxProduct);
    }

    private static int findMaxProduct(int[] arr) {
        if(arr.length < 2){
            System.out.println("Array should have at least two elements.");
            return 0;
        }

        if(arr.length == 2){
            return arr[0] * arr[1];
        }

        int smallest = arr[0] < arr[1] ? arr[0] : arr[1];
        int secondSmallest = arr[0] < arr[1] ? arr[1] : arr[0];
        int largest = arr[0] > arr[1] ? arr[0] : arr[1];
        int secondLargest = arr[0] > arr[1] ? arr[1] : arr[0];


        for(int i = 2 ; i < arr.length ; i++){

            if(arr[i] < smallest){
                secondSmallest = smallest;
                smallest = arr[i];
            } else if(arr[i] < secondSmallest){
                secondSmallest = arr[i];
            }

            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            } else if(arr[i] > secondLargest){
                secondLargest = arr[i];
            }
        }

        int firstProduct = largest * secondLargest;
        int secondProduct = smallest * secondSmallest;

        return Math.max(firstProduct, secondProduct);
    }
}
