package org.example.stack;

import java.util.Stack;

public class PrintNextLargerElement {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 6, 1, 8};
        printNextLargerElements(arr);
    }

    private static void printNextLargerElements(int[] arr) {
        Stack<Integer> st = new Stack<>();
        st.push(arr[0]);

        for(int i = 1 ; i < arr.length ; i++){
            while (!st.isEmpty() && st.peek() < arr[i]){
                st.pop();
                System.out.print(arr[i] + " ");
            }
            st.push(arr[i]);
        }

        while (!st.isEmpty()){
            System.out.print(-1 + " ");
            st.pop();
        }
    }
}
