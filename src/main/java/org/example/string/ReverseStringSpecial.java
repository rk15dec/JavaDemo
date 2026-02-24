package org.example.string;

public class ReverseStringSpecial {
    public static void main(String[] args) {
        String input = "a,b$c";
        String result = reverseStringSpecial(input);
        System.out.println("Reversed string: " + result);
    }

    //Time complexity: O(n) where n is the length of the input string
    //Space complexity: O(n) for the character array
    private static String reverseStringSpecial(String input) {
        char[] ch = input.toCharArray();
        int left = 0;
        int right = ch.length - 1;

        while (left < right){
            if(!Character.isLetter(ch[left])){
                left++;
            } else if(!Character.isLetter(ch[right])){
                right--;
            } else {
                char temp = ch[left];
                ch[left] = ch[right];
                ch[right] = temp;
                left++;
                right--;
            }
        }

        return new String(ch);
    }
}
