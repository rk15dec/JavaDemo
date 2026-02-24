package org.example.string.longest;

import java.util.HashMap;
import java.util.Map;

//Smallest Substring which contains all the character in a given patterm
public class SmallestSubstringContainsAllCharacterOfGivenPattern {

    public static void main(String[] args) {
        String str = "ADOBECODEBANC";
        String pattern = "ABC";

        String result = findSmallestSubstring(str, pattern);
        System.out.println("Smallest substring: " + result);
    }

    private static String findSmallestSubstring(String str, String pattern) {

        if(str == null || str.length() == 0 || pattern == null || pattern.length() == 0){
            return "";
        }

        Map<Character,Integer> map = new HashMap<>();
        int matchedElement = 0;
        int start = 0;
        int minSubstringLength = Integer.MAX_VALUE;
        int minSubstringStart = 0;

        for(int i = 0 ; i < pattern.length() ; i++){
            map.put(pattern.charAt(i) , map.getOrDefault(pattern.charAt(i) , 0) + 1);
        }

        for(int end = 0 ; end < str.length() ; end++){
            char currentChar = str.charAt(end);
            if(map.containsKey(currentChar)){
                map.put(currentChar , map.get(currentChar) - 1);
                if(map.get(currentChar) >= 0){
                    matchedElement++;
                }
            }

            while (matchedElement == pattern.length()){
                if(end - start + 1 < minSubstringLength){
                    minSubstringLength = end -start + 1;
                    minSubstringStart = start;
                }

                char charAtStart = str.charAt(start++);
                if(map.containsKey(charAtStart)){
                    if(map.get(charAtStart) == 0){
                        matchedElement--;
                    }
                    map.put(charAtStart, map.get(charAtStart) + 1);
                }
            }
        }

        if(minSubstringLength > str.length()){
            return "";
        }
        return str.substring(minSubstringStart, minSubstringStart + minSubstringLength);
    }
}
