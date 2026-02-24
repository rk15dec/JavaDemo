package org.example.stack;

import java.util.Stack;



public class SortStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(30);
        st.push(-5);
        st.push(18);
        st.push(14);
        st.push(-3);
        sortStack(st);
        printStack(st);
    }

    private static void sortStack(Stack<Integer> st) {
        if(!st.isEmpty()){
            int x = st.pop();
            sortStack(st);
            insertWithSort(st,x);
        }
    }

    private static void insertWithSort(Stack<Integer> st, int x) {
        if(st.size() == 0 || st.peek() < x){
            st.push(x);
        }else{
            int a = st.pop();
            insertWithSort(st,x);
            st.push(a);
        }
    }


    // Print stack from top to bottom
    private static void printStack(Stack<Integer> stack) {
        System.out.println(stack);
    }
}
