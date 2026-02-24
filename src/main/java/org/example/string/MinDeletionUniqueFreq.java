package org.example.string;

import java.util.HashSet;
import java.util.Set;

public class MinDeletionUniqueFreq {
    public static void main(String[] args) {
        String s = "aaabbbcc";
        int minDeletions = minDeletionsToUniqueFrequencies(s);
        System.out.println("Minimum deletions to make frequencies unique: " + minDeletions);
    }

    private static int minDeletionsToUniqueFrequencies(String s) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        int deletions = 0;
        Set<Integer> set = new HashSet<>();

        for(int f : freq){
            while(f > 0 && set.contains(f)){
                f--;
                deletions++;
            }
            if(f > 0){
                set.add(f);
            }
        }
        return deletions;
    }
}
