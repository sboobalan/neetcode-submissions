class Solution {

    private int f(int[] prices, int buy, int index) {

        if (index == prices.length - 1) {
            if (buy == 1) {
                return Integer.MIN_VALUE;
            } else {
                return prices[index];
            }
        }
        if (buy == 1) {
            return Math.max(-prices[index] + f(prices, 0, index + 1), 
                    f(prices, 1, index + 1));
        } else {
            return Math.max(prices[index], f(prices, 0, index + 1));
        }
    }

    public int maxProfit(int[] prices) {
        int profit = f(prices, 1, 0);
        return profit < 0 ? 0 : profit;
    }
}
