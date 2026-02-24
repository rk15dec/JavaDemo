package org.example.array;

public class BestTimeToBuySellStock {
    public static void main(String[] args) {
        //int[] prices = {7, 1, 5, 3, 6, 4}; // max profit = 5 (buy at 1 and sell at 6)
        int[] prices = {3, 1, 4, 8, 7, 2, 5}; // max profit = 7 (buy at 1 and sell at 8)
        int maxProfit = maxProfit(prices);
        System.out.println("Maximum profit: " + maxProfit);
    }

    private static int maxProfit(int[] prices) {

        if(prices.length == 0){
            return 0; // No prices available
        }

        int minPrice = prices[0];
        int profit = 0;
        int maxProfit = 0;

        for(int stockPrice : prices){
            minPrice = Math.min(minPrice, stockPrice);
            profit = stockPrice - minPrice;
            maxProfit = Math.max(maxProfit, profit);
        }

        return maxProfit;
    }
}
