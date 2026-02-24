package org.example.string.longest;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        String str = "abcabcbb";
        int length = longestSubstringWithoutRepeatingCharacter(str);
        System.out.println("Length of the longest substring without repeating characters: " + length);
        int length1 = longestSubstringWithoutRepeatingCharacterWithSlidingWindow(str);
        System.out.println("Length of the longest substring without repeating characters using sliding window: " + length1);
    }

    // Time complexity: O(n) where n is the length of the string
    // Space complexity: O(min(m,n)) where m is the size of the character set
    private static int longestSubstringWithoutRepeatingCharacter(String str) {

        if(str == null || str.length() == 0){
            return 0;
        }
        int maxLength = -1;
        int start = 0;
        int end = 0;
        HashMap<Character,Integer> map = new HashMap<>(); // character and its last index

        while (end < str.length()){
            char ch = str.charAt(end);
            if(map.containsKey(ch)){
                start = Math.max(start, map.get(ch) + 1); // move the start pointer to the right of the last occurrence of the character
            }
            map.put(ch, end); // update the last index of the character
            maxLength = Math.max(maxLength, end - start + 1); // update the maximum length
            end++; // move the end pointer to the right
        }

        return maxLength;
    }

    // Time complexity: O(n) where n is the length of the string
    // Space complexity: O(min(m,n)) where m is the size of the character set
    // This method uses a sliding window approach to find the longest substring without repeating characters.
    private static int longestSubstringWithoutRepeatingCharacterWithSlidingWindow(String str) {
        if(str == null || str.length() == 0){ // edge case: if the string is null or empty, return 0
            return 0;
        }
        int maxLength = -1; // initialize maxLength to -1, it will be updated with the length of the longest substring without repeating characters
        HashMap<Character,Integer> map = new HashMap<>(); // character and its last index
        int windowStart = 0; // initialize the start of the sliding window

        for(int windowEnd = 0 ; windowEnd < str.length() ; windowEnd++){
            char ch = str.charAt(windowEnd); // get the current character at the end of the window
            map.put(ch , map.getOrDefault(ch, 0) + 1); // update the count of the current character in the map

            while(map.size() < windowEnd - windowStart + 1){
                char leftChar = str.charAt(windowStart); // get the character at the start of the window
                map.put(leftChar , map.get(leftChar) - 1); // decrease the count of the left character in the map
                if(map.get(leftChar) == 0){
                    map.remove(leftChar); // if the count of the left character becomes 0, remove it from the map
                }
                windowStart++; // move the start of the window to the right
            }

            if(map.size() == windowEnd - windowStart + 1){ // if the size of the map is equal to the size of the current window, it means all characters in the window are unique
                maxLength = Math.max(maxLength, windowEnd - windowStart + 1); // update the maximum length
            }
        }
        return maxLength;
    }
}
