package org.example.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class SortArrayBasedOnFrequencyAndOccurence {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 1, 1, 2, 2, 3);
        sortByFrequencyAndOccurrence(list);
        System.out.println(list);
    }

    private static void sortByFrequencyAndOccurrence(List<Integer> list) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : list) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        Collections.sort(list , (a,b) -> {
            int freqA = frequencyMap.get(a);
            int freqB = frequencyMap.get(b);

            if(freqA != freqB){
                return Integer.compare(freqB, freqA); // Sort by frequency in descending order
            }
            return 0; // If frequencies are the same, maintain original order
        });

    }
}
