package org.example.string;

//Longest Prefix Suffix
public class LPrefixSuffixExample {
    public static void main(String[] args) {
        String s = "ababcab";
        int lps = longestPrefixSuffix(s);
        System.out.println("Longest prefix which is also suffix: " + lps);
    }

    private static int longestPrefixSuffix(String str) {
        int n = str.length();

        // Try all possible lengths from n-1 down to 1
        for (int len = n - 1; len > 0; len--) {

            String prefix = str.substring(0, len);
            String suffix = str.substring(n - len);

            if (prefix.equals(suffix)) {
                return len;
            }
        }

        return 0;

    }
}
