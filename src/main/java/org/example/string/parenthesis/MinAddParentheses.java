package org.example.string.parenthesis;

import java.util.Stack;

public class MinAddParentheses {
    public static void main(String[] args) {
        String s = "())";
        int minAdd = minAddToMakeValidUsingStack(s);
        System.out.println("Minimum parentheses to add: " + minAdd);
        int minAdd1 = minAddToMakeValid(s);
        System.out.println("Minimum parentheses to add: " + minAdd1);
    }

    // The stack-based approach involves using a stack to keep track of unmatched open parentheses. Whenever we encounter an open parenthesis, we push it onto the stack. When we encounter a close parenthesis, we check if there is a corresponding open parenthesis on the stack. If there is, we pop it from the stack. If there isn't, it means we need an additional open parenthesis, so we increment the count of needed parentheses. After processing the entire string, the total minimum parentheses needed will be the sum of unmatched open parentheses (the size of the stack) and unmatched close parentheses (the count we maintained).
    private static int minAddToMakeValidUsingStack(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);

            if(ch == '(') {
                st.push(ch);
            } else {
                if(!st.isEmpty() && st.peek() == '('){
                    st.pop();
                }else {
                    st.push(ch);
                }
            }
        }

        return st.size();
    }

    // The idea is to keep track of the count of open and close parentheses. Whenever we encounter an open parenthesis, we increment the open count. When we encounter a close parenthesis, we check if there is an unmatched open parenthesis (openCount > 0). If there is, we can match it and decrement the open count. If there isn't, it means we need an additional open parenthesis, so we increment the close count. Finally, the total minimum parentheses needed will be the sum of unmatched open and close parentheses.
    private static int minAddToMakeValid(String s) {
        int openCount = 0;
        int closeCount = 0;

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);

            if(ch == '('){
                openCount++;
            } else {
                if(openCount > 0){
                    openCount--;
                } else {
                    closeCount++;
                }
            }
        }

        return openCount + closeCount;
    }
}
