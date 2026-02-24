package org.example.string.parenthesis;

import java.util.Stack;

public class ValidParenthesis {
    public static void main(String[] args) {
        String s = "({[]})";
        boolean isValid = isValidParenthesis(s);
        System.out.println("Is the string a valid parenthesis? " + isValid);
    }

    private static boolean isValidParenthesis(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' || ch == '['){
                st.push(ch);
            } else {
                if(st.isEmpty()){
                    return false;
                }
                if(ch == '}' && st.peek() != '{') return false;
                if(ch == ')' && st.peek() != '(') return false;
                if(ch == ']' && st.peek() != '[') return false;
                st.pop();
            }
        }
        return st.isEmpty();
    }
}
