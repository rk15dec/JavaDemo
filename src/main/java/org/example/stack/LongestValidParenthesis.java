package org.example.stack;

import java.sql.PreparedStatement;
import java.util.Stack;

public class LongestValidParenthesis {
    public static void main(String[] args) {
        System.out.println(longestValidParentheses("(()") +" "+longestValidParentheses_1("(()"));
        System.out.println(longestValidParentheses(")()())") +" "+longestValidParentheses_1(")()())"));
    }

    private static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);  // Base for valid substring

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                if(!stack.isEmpty())
                    stack.pop();
                if(!stack.isEmpty())
                    maxLength = Math.max(maxLength , i - stack.peek());
                else
                    stack.push(i);
            }
        }
        return maxLength;
    }

    private static int longestValidParentheses_1(String str){
        int open = 0 , close = 0;
        int maxLength = 0;

        // Left to Right
        for(char ch : str.toCharArray()){
            if(ch == '('){
                open++;
            }else {
                close++;
            }

            if(open == close){
                int len = open + close;
                maxLength = Math.max(maxLength, len);
            } else if (close > open) {
                open = close = 0;
            }
        }

        // Right to Left
        open = close = 0;
        for(int i = str.length() - 1; i >= 0; i--){
            char ch = str.charAt(i);
            if(ch == '(') open++;
            else close++;

            if(open == close){
                maxLength = Math.max(maxLength, open + close);
            } else if(open > close){
                open = close = 0;
            }
        }

        return maxLength;
    }
}
