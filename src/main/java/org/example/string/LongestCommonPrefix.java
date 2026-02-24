package org.example.string;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] strs = {"flower", "flow", "flight"};
        String longestPrefix = longestCommonPrefix(strs);
        System.out.println("Longest common prefix: " + longestPrefix);
    }

    private static String longestCommonPrefix(String[] strs) {
        if(strs == null || strs.length == 0){
            return "";
        }

        String prefix = strs[0];

        for(String s : strs){
            int i = 0;
            while (i < Math.min(prefix.length() , s.length()) && prefix.charAt(i) == s.charAt(i)){
                i++;
            }
            prefix = prefix.substring(0, i);
        }
        return prefix;
    }
}
