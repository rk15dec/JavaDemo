package org.example.string.longest;

public class LongestPalindromSubSequence {
    public static void main(String[] args) {
        String s = "bbbab";
        int length = lpsSubSequence(s,0 , s.length() - 1);
        System.out.println("Length of the longest palindromic subsequence: " + length);
        int length1 = longestPalindromeSubseqDP(s,s.length());
        System.out.println("Length of the longest palindromic subsequence: " + length1);
    }

    private static int lpsSubSequence(String s, int start, int end) {
        if(start > end) return 0;
        if(start == end) return 1;

        if(s.charAt(start) == s.charAt(end)){
            return 2 + lpsSubSequence(s, start + 1, end - 1);
        }
        return Math.max(lpsSubSequence(s, start + 1, end),
                lpsSubSequence(s, start, end - 1));
    }


    private static int longestPalindromeSubseqDP(String s, int length) {
        int[][] dp  = new int[length][length];

        for(int i = 0 ; i < length ; i++){
            dp[i][i] = 1; //every single character is a palindrome
        }

        for(int i = length - 2 ; i >= 0 ; i--){
            for(int j = i + 1 ; j < length ; j++){
                if(s.charAt(i) == s.charAt(j)){
                    dp[i][j] = 2 + dp[i+1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i+1][j], dp[i][j-1]);
                }
            }
        }
        return dp[0][length - 1];
    }


}
