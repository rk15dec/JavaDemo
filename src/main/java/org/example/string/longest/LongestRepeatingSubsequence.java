package org.example.string.longest;

public class LongestRepeatingSubsequence {
    public static void main(String[] args) {
        String s = "aabb";
        int length = longestRepeatingSubsequenceRecursive(s, s.length(), s.length()); // Output
        System.out.println("Length of the longest repeating subsequence: " + length);
        int length1 = longestRepeatingSubsequenceDP(s, s.length(), s.length());
        System.out.println("Length of the longest repeating subsequence: " + length1);
    }

    private static int longestRepeatingSubsequenceRecursive(String s, int n, int m) {
        if(n == 0 || m == 0){
            return 0;
        }

        if(s.charAt(n-1) == s.charAt(m-1) && n != m){
            return 1 + longestRepeatingSubsequenceRecursive(s , n-1 , m-1);
        }
        return Math.max(longestRepeatingSubsequenceRecursive(s , n-1 , m) , longestRepeatingSubsequenceRecursive(s , n , m-1));
    }

    private static int longestRepeatingSubsequenceDP(String s, int n, int m) {
        int[][] dp = new int[n+1][m+1];

        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= m ; j++){
                if(s.charAt(i-1) == s.charAt(j-1) && i != j){
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j] , dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
}
