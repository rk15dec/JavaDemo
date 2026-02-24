package org.example.string;

import java.util.Stack;

public class RemoveDuplicatesK {
    public static void main(String[] args) {
        String s = "deeedbbcccbdaa";
        int k = 3;
        String result = removeDuplicatesK(s, k);
        System.out.println("Result after removing duplicates: " + result);
    }

    private static String removeDuplicatesK(String s, int k) {
        Stack<int[]> st = new Stack<>();

        for(int i = 0 ; i < s.length() ; i++){
            if(!st.isEmpty() && s.charAt(st.peek()[0]) == s.charAt(i)){
                st.peek()[1]++;
            } else {
                st.push(new int[]{i, 1});
            }

            if(st.peek()[1] == k){
                st.pop();
            }
        }

        StringBuffer sb = new StringBuffer();
        while(!st.isEmpty()){
            int[] top = st.pop();
            while (top[1]-- > 0){
                sb.append(s.charAt(top[0]));
            }
        }
        return sb.reverse().toString();
    }
}
