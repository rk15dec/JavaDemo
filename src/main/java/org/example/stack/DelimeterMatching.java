package org.example.stack;

import java.util.Stack;

public class DelimeterMatching {
    public static void main(String[] args) {
        String str = "a [ b + { c * (u - r) } ]}";
        if (isBalanced(str)) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }

    private static boolean isBalanced(String str) {
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);

            if(ch == '{' || ch == '[' || ch == '('){
                st.push(ch);
            }
            if(ch == '}' || ch == ']' || ch == ')'){
                /*
                    if(st.isEmpty()) return false;
                    if(ch == '}' && st.peek() != '{') return false;
                    if(ch == ')' && st.peek() != '(') return false;
                    if(ch == ']' && st.peek() != '[') return false;
                    st.pop();
                */

                if(!st.isEmpty() && ((ch == '}' && st.peek() == '{') ||  (ch == ')' && st.peek() == '(') || (ch == ']' && st.peek() == '['))){
                    st.pop();
                }else {
                    System.out.println("Not a valid bracket at index "+ i);
                    return false;
                }

            }
        }
        return st.isEmpty();
    }
}
