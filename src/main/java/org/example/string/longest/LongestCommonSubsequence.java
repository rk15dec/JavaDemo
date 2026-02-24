package org.example.string.longest;

public class LongestCommonSubsequence {
    public static void main(String[] args) {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";
        int lcsLength = longestCommonSubsequenceRecursive(s1, s2, s1.length(), s2.length());
        System.out.println("Length of LCS is " + lcsLength);
        int lcsLength1 = longestCommonSubsequenceDP(s1, s2, s1.length(), s2.length());
        System.out.println("Length of LCS is " + lcsLength1);
    }

    private static int longestCommonSubsequenceRecursive(String s1, String s2, int n, int m) {
        if (n == 0 || m == 0) {
            return 0;
        }
        if (s1.charAt(n - 1) == s2.charAt(m - 1)) {
            return 1 + longestCommonSubsequenceRecursive(s1, s2, n - 1, m - 1);
        }
        return Math.max(longestCommonSubsequenceRecursive(s1, s2, n - 1, m),
                longestCommonSubsequenceRecursive(s1, s2, n, m - 1));
    }

    private static int longestCommonSubsequenceDP(String s1, String s2, int n, int m) {
        int[][] dp = new int[n+1][m+1];

        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= m ; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
}