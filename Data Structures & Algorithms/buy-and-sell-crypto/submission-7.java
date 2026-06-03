class Solution {

    private int func(int[] prices, int index, int buy) {
        if (index == prices.length - 1) {
            if (buy == 1) {
                return Integer.MIN_VALUE;
            }
            else {
                return prices[index];
            }
        }

        int notPick = 0, pick = 0;
        if (buy == 1) {
            notPick = func(prices, index + 1, 1);
            pick = -prices[index] + func(prices, index + 1, 0);
            return Math.max(notPick, pick);
        } else {
            notPick = func(prices, index + 1, 0);
            pick = prices[index];
            return Math.max(notPick, pick);
        }
    }

    public int maxProfit(int[] prices) {
        int profit = func(prices, 0, 1);
        return Math.max(profit, 0);
    }
}
