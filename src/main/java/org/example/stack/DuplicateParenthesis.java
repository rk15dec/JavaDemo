package org.example.stack;

import java.util.Stack;

public class DuplicateParenthesis {
    public static void main(String[] args) {
        String exp = "((x+y)) + z";
        String exp1 = "(x+y)";
        System.out.println("The expreseion "+ exp +" has duplicate parenthesis "+ duplicateparenthesis(exp));
        System.out.println("The expreseion "+ exp1 +" has duplicate parenthesis "+ duplicateparenthesis(exp1));
    }

    private static boolean duplicateparenthesis(String str) {
        Stack<Character> st = new Stack<>();
        for(char ch : str.toCharArray()){
            if(ch != ')'){
                st.push(ch);
            }else {
                if(st.peek() == '('){
                    return true;
                }
                while (st.peek() != '('){
                    st.pop();
                }
                st.pop();
            }
        }
        return false;
    }
}
