package org.example.string;

public class ValidAnagram {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        boolean isAnagram = isValidAnagram(s, t);
        System.out.println("Are the two strings anagrams? " + isAnagram);
    }

    private static boolean isValidAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] charCount = new int[26];

        for(int i = 0 ; i < s.length() ; i++){
            charCount[s.charAt(i) - 'a']++;
            charCount[t.charAt(i) - 'a']--;
        }

        for(int i = 0 ; i < 26 ; i++){
            if(charCount[i] != 0){
                return false;
            }
        }
        return true;
    }
}
