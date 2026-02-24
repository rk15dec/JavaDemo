package org.example.string.longest;

public class LongestCommonSubstring {
    public static void main(String[] args) {
        String s1 = "abcde";
        String s2 = "abfce";
        int longestLength = longestCommonSubstringRecursive(s1, s2, s1.length() , s2.length() , 0);
        System.out.println("Length of the longest common substring: " + longestLength);
        int longestLength1 = longestCommonSubstringDP(s1, s2, s1.length() , s2.length());
        System.out.println("Length of the longest common substring: " + longestLength1);
    }

    private static int longestCommonSubstringRecursive(String s1, String s2, int n, int m, int countOfLCS) {
        if(n == 0 || m == 0){
            return countOfLCS;
        }
        if(s1.charAt(n-1) == s2.charAt(m-1)){
            countOfLCS = longestCommonSubstringRecursive(s1, s2, n-1, m-1, countOfLCS+1);
        }
        int count1 = longestCommonSubstringRecursive(s1, s2, n-1, m, 0);
        int count2 = longestCommonSubstringRecursive(s1, s2, n, m-1, 0);
        return Math.max(countOfLCS , Math.max(count1, count2));
    }

    private static int longestCommonSubstringDP(String s1, String s2, int n, int m) {

        if(n == 0 || m == 0){
            return 0;
        }
        int[][] dp = new int[n+1][m+1];
        int maxLength = 0;

        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= m ; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                    maxLength = Math.max(maxLength, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        return maxLength;
    }
}
