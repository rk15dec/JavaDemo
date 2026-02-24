package org.example.stack;

import java.util.Arrays;
import java.util.Stack;

/*
    Prices:   [100  80  60  70  60  75  85]
    PGE:      [-1  100  80  80  70  80  100]
    Spans:    [1    1   1   2   1   4   6 ]
*/

public class StockSpan {
    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int n = prices.length;
        int[] s = new int[n];
        callSpan(prices, n, s);
        System.out.println(Arrays.toString(s));
    }

    private static void callSpan(int[] prices, int n, int[] s) {
        Stack<Integer> st = new Stack<>();
        st.push(0);
        s[0] = 1;

        for(int i = 1 ; i < prices.length ; i++){
            while (!st.isEmpty() && prices[st.peek()] <= prices[i]){
                st.pop();
            }
            s[i] = st.isEmpty() ? (i+1) : i -st.peek();
            st.push(i);
        }
    }
}
