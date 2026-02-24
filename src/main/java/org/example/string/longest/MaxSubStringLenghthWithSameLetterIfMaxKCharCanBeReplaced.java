package org.example.string.longest;

import java.util.HashMap;
import java.util.Map;

public class MaxSubStringLenghthWithSameLetterIfMaxKCharCanBeReplaced {
    public static void main(String[] args) {
        String s = "bccbababd";
        int k = 2;
        int result = characterReplacement(s, k);
        System.out.println("Maximum substring length: " + result);
    }

    private static int characterReplacement(String str, int k) {

        if(str == null || str.length() == 0 || k <= 0 || k > str.length()){
            return -1;
        }
        int maxLength = Integer.MIN_VALUE;
        int start , end, maxFreq;
        start = end = maxFreq = 0;
        Map<Character,Integer> map = new HashMap<>();

        while (end < str.length()){
            char currentChar = str.charAt(end);
            map.put(currentChar , map.getOrDefault(currentChar , 0) + 1);
            maxFreq = Math.max(maxFreq , map.get(currentChar));

            if(end - start + 1 - maxFreq > k){
                char startChar = str.charAt(start);
                map.put(startChar, map.get(startChar) - 1);
                start++;
            }
            maxLength = Math.max(maxLength, end - start +1);
            end++;
        }
        return maxLength;
    }
}
