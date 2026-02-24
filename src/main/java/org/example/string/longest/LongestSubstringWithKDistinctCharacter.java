package org.example.string.longest;

import java.util.HashMap;

public class LongestSubstringWithKDistinctCharacter {
    public static void main(String[] args) {
        String str = "eceba";
        int k = 2;
        int length = longestSubstringWithKDistinct(str, k);
        System.out.println("Length of the longest substring with at most " + k + " distinct characters: " + length);
        int length1 = longestSubstringWithKDistinctWithSlidingWindow(str, k);
        System.out.println("Length of the longest substring with at most " + k + " distinct characters using sliding window: " + length1);
    }

    // Time complexity: O(n) where n is the length of the string
    // Space complexity: O(k) where k is the number of distinct characters allowed in the substring
    private static int longestSubstringWithKDistinct(String str, int k) {
        if(str == null || str.length() == 0 || k <= 0) return 0;
        HashMap<Character, Integer> map = new HashMap<>(); // character and its last index
        int maxLength = -1; // initialize maxLength to -1, it will be updated with the length of the longest substring with at most k distinct characters
        int start = 0; // initialize the start of the sliding window
        int end = 0; // initialize the end of the sliding window

        while (end < str.length()){
            char ch = str.charAt(end); // get the current character at the end of the window
            map.put(ch, map.getOrDefault(ch, 0) + 1); // update the count of the current character in the map

            while(map.size() > k){ // if the size of the map is greater than k, it means we have more than k distinct characters in the current window
                char leftChar = str.charAt(start); // get the character at the start of the window
                map.put(leftChar, map.get(leftChar) - 1); // decrease the count of the left character in the map
                if(map.get(leftChar) == 0){
                    map.remove(leftChar); // if the count of the left character becomes 0, remove it from the map
                }
                start++; // move the start of the window to the right
            }
            maxLength = Math.max(maxLength, end - start + 1); // update the maximum length
            end++; // move the end of the window to the right
        }

        return maxLength;
    }

    // Time complexity: O(n) where n is the length of the string
    // Space complexity: O(k) where k is the number of distinct characters allowed in the substring
    // This method uses a sliding window approach to find the longest substring with at most k distinct characters.
    private static int longestSubstringWithKDistinctWithSlidingWindow(String str, int k) {
        if(str == null || str.length() == 0 || k <= 0) return 0; // edge case: if the string is null or empty, or k is less than or equal to 0, return 0
        HashMap<Character, Integer> map = new HashMap<>(); // character and its last index
        int maxLength = -1; // initialize maxLength to -1, it will be updated with the length of the longest substring with at most k distinct characters
        int windowStart = 0; // initialize the start of the sliding window

        for(int windowEnd = 0 ; windowEnd < str.length() ; windowEnd++){
            char ch = str.charAt(windowEnd); // get the current character at the end of the window
            map.put(ch, map.getOrDefault(ch, 0) + 1); // update the count of the current character in the map

            while(map.size() > k){ // if the size of the map is greater than k, it means we have more than k distinct characters in the current window
                char leftChar = str.charAt(windowStart); // get the character at the start of the window
                map.put(leftChar, map.get(leftChar) - 1); // decrease the count of the left character in the map
                if(map.get(leftChar) == 0){
                    map.remove(leftChar); // if the count of the left character becomes 0, remove it from the map
                }
                windowStart++; // move the start of the window to the right
            }
            if(map.size() == k) {
                maxLength = Math.max(maxLength, windowEnd - windowStart + 1); // update the maximum length
            }
        }
        return maxLength;
    }
}
