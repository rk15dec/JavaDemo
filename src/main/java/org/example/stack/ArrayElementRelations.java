package org.example.stack;

import java.util.Arrays;
import java.util.Stack;

public class ArrayElementRelations {
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8};
        int[] prevS = getPrevSmaller(arr);
        int[] prevL = getPrevLarger(arr);
        int[] nextS = getNextSmaller(arr);
        int[] nextL = getNextLarger(arr);


        System.out.println("Previous Smaller: " + Arrays.toString(prevS));
        System.out.println("Previous Larger: " + Arrays.toString(prevL));
        System.out.println("Next Smaller: " + Arrays.toString(nextS));
        System.out.println("Next Larger: " + Arrays.toString(nextL));
    }

    private static int[] getPrevSmaller(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for(int i = 0 ; i < arr.length ; i++){
            while (!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                result[i] = arr[st.peek()];
            }else {
                result[i] = -1;
            }
            st.push(i);
        }
        return result;
    }

    private static int[] getPrevLarger(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for(int i = 0 ; i < arr.length ; i++){
            while (!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                result[i] = arr[st.peek()];
            }else {
                result[i] = -1;
            }
            st.push(i);
        }
        return result;
    }

    private static int[] getNextSmaller(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for(int i = arr.length - 1 ; i >= 0 ; i--){
            while (!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }

            if(!st.isEmpty()){
                result[i] = arr[st.peek()];
            }else {
                result[i] = -1;
            }
            st.push(i);
        }
        return result;
    }

    private static int[] getNextLarger(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for(int i = arr.length - 1 ; i >= 0 ; i--){
            while (!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }

            if(!st.isEmpty()){
                result[i] = arr[st.peek()];
            }else {
                result[i] = -1;
            }
            st.push(i);
        }
        return result;
    }

}
