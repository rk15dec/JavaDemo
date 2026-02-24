package org.example.string;

public class ValidPalindrome {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        boolean isPalindrome = isValidPalindrome(s);
        System.out.println("Is the string a valid palindrome? " + isPalindrome);
    }

    private static boolean isValidPalindrome(String s) {
        String cleanedString = s.replaceAll("[^a-zA-z0-9]", "").toLowerCase();
        int i = 0;
        int j = cleanedString.length() - 1;

        while (i <= j){
            if(cleanedString.charAt(i) != cleanedString.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
