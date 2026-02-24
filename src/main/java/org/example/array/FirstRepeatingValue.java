package org.example.array;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatingValue {
    public static void main(String[] args) {

        int[] arr = {10, 5, 3, 4, 3, 5, 6};
        int firstRepeating = findFirstRepeating(arr);
        if (firstRepeating != -1) {
            System.out.println("First repeating value: " + firstRepeating);
        } else {
            System.out.println("No repeating value found.");
        }
    }

    private static int findFirstRepeating(int[] arr) {
        int firstRepeating = -1;
        Set<Integer> s = new HashSet<>();

        for (int i = arr.length-1 ; i >= 0 ; i--) {
            if(s.contains(arr[i])){
                firstRepeating = arr[i];
            } else {
                s.add(arr[i]);
            }
        }

        return firstRepeating;
    }
}
