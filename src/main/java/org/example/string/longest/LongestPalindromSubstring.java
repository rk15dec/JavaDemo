package org.example.string.longest;

public class LongestPalindromSubstring {
    public static void main(String[] args) {
        String str = "babad"; // Output can be "aba" or "bab"
        //String str = "forgeeksskeegfor"; // Output can be "geeksskeeg"
        int longestPalindrome = longestPalindromeDP(str, str.length());
        System.out.println("Longest palindromic substring: " + longestPalindrome);
        int lpsSubstring = lpsSubstring(str, 0, str.length() - 1);
        System.out.println("Longest palindromic substring: " + lpsSubstring);
    }

    private static int longestPalindromeDP(String str, int n) {
        if(str == null || str.length() < 1) return 0;
        boolean[][] dp = new boolean[n][n];
        int maxLps = 1;
        int maxStart = 0;

        for (int i = 0 ; i < n ; i++){ //every single character is a palindrome
            dp[i][i] = true;
        }

        for(int i = n - 2 ; i >= 0 ; i--){
            for(int j = i + 1 ; j < n ; j++){
                if(str.charAt(i) == str.charAt(j)) {
                    if(dp[i+1][j-1] || j - i == 1){
                        dp[i][j] = true;
                        if(maxLps < j - i + 1){
                            maxLps = j - i + 1;
                            maxStart = i;
                        }
                    }
                }
            }
        }
        System.out.println("The longest palindromic substring is: " + str.substring(maxStart, maxStart + maxLps));
        return maxLps;
    }

    private static int lpsSubstring(String str, int start, int end) {
        if(start > end) return 0;
        if(start == end) return 1;

        if(str.charAt(start) == str.charAt(end)) {
            int lpsRemainingLength = end - start - 1;
            if (lpsRemainingLength == lpsSubstring(str, start + 1, end - 1)) {
                return lpsRemainingLength + 2;
            }
        }
        return Math.max(lpsSubstring(str , start + 1 , end) , lpsSubstring(str , start , end - 1));
    }
}
