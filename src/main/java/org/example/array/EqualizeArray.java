package org.example.array;

import java.util.HashMap;
import java.util.Map;

//Minimum Deletions to Equalize Array
public class EqualizeArray {

    public static void main(String[] args) {
        int[] arr = {3, 3, 2, 1, 3};
        System.out.println(minDeletions(arr)); // Output: 2
    }

    public static int minDeletions(int[] arr) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        int maxFreq = 0;

        for (int num : arr) {
            int count = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, count);
            maxFreq = Math.max(maxFreq, count);
        }

        return arr.length - maxFreq;
    }

}
