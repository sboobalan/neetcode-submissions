class Solution {

    private int func(int[] prices, int index, int buy, int[][] dp) {
        if (index == prices.length - 1) {
            if (buy == 1) {
                return Integer.MIN_VALUE;
            }
            else {
                return prices[index];
            }
        }

        if (dp[index][buy] != -1) return dp[index][buy];
        if (buy == 1) {
            return dp[index][buy] = Math.max(func(prices, index + 1, 1, dp), 
                            -prices[index] + func(prices, index + 1, 0, dp));
        } else {
            return dp[index][buy] = Math.max(func(prices, index + 1, 0, dp), 
                                    prices[index]);
        }
    }

    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];

        for (int i = 0; i < dp.length; i++) Arrays.fill(dp[i], -1);

        int profit = func(prices, 0, 1, dp);
        return Math.max(profit, 0);
    }
}
