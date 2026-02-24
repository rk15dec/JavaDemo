package org.example.string;

public class VowelConsonantCounter {
    public static void main(String[] args) {
        String input = "Hello World";
        countVowelsAndConsonants(input);
    }

    private static void countVowelsAndConsonants(String input) {
        int vowelCount = 0;
        int consonantCount = 0;

        String vowels = "AEIOUaeiou";

        for (char ch : input.toCharArray()) {
            if (vowels.indexOf(ch) != -1) {
                vowelCount++;
            } else if (Character.isLetter(ch)) {
                consonantCount++;
            }
        }

        System.out.println("Number of vowels: " + vowelCount);
        System.out.println("Number of consonants: " + consonantCount);
    }
}
