package org.example.string;

public class RemoveConsecutiveCharacter {
    public static void main(String[] args) {
        String s = "aaabbccdee";
        String result = removeConsecutiveCharacters(s);
        System.out.println("String after removing consecutive characters: " + result);
    }

    private static String removeConsecutiveCharacters(String s) {
        if(s == null || s.length() == 0) {
            return s; // Return the original string if it's null or empty
        }

        StringBuilder result = new StringBuilder();
        result.append(s.charAt(0)); // Add the first character to the result
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                result.append(s.charAt(i)); // Append the character if it's different from the previous one
            }
        }
        return result.toString();
    }
}
