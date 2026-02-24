package org.example.array;

import java.util.HashSet;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 2};
        boolean hasDuplicate = containsDuplicate(arr);
        System.out.println("Contains duplicate: " + hasDuplicate);
    }

    private static boolean containsDuplicate(int[] arr) {
        if (arr == null || arr.length == 0) {
            return false; // No duplicates in an empty array
        }

        HashSet<Integer> seen = new HashSet<>();

        for (int num : arr) {
            if (seen.contains(num)) {
                return true; // Duplicate found
            }
            seen.add(num);
        }

        return false; // No duplicates found
    }
}
