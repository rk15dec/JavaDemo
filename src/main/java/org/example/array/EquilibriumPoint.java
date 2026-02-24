package org.example.array;

public class EquilibriumPoint {
    public static void main(String[] args) {
        //int[] arr = {1, 3, 5, 2, 2}; //output: 2
        //int[] arr = {1, 2, 3}; //output: -1
        int[] arr = {1, 6, 7, 0, 7}; //output: 2
        int equilibriumIndex = findEquilibriumPoint(arr);
        if (equilibriumIndex != -1) {
            System.out.println("Equilibrium point found at index: " + equilibriumIndex);
        } else {
            System.out.println("No equilibrium point found.");
        }
    }

    private static int findEquilibriumPoint(int[] arr) {
        if(arr == null || arr.length == 0){
            return -1;
        }

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum - arr[i]; // right sum

            if (leftSum == sum) {
                return i; // equilibrium point found
            }

            leftSum = leftSum + arr[i]; // update left sum for next iteration
        }
        return -1;
    }
}
