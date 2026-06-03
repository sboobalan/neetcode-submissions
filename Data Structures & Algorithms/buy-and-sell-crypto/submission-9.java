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

        dp[prices.length - 1][1] = Integer.MIN_VALUE;
        dp[prices.length - 1][0] = prices[prices.length - 1];
 
        for (int index = prices.length - 2; index >= 0; index--) {
            for (int buy = 0; buy <= 1; buy++) {
                if (buy == 1) {
                    dp[index][buy] = Math.max(dp[index + 1][1], 
                                    -prices[index] + dp[index + 1][0]);
                } else {
                    dp[index][buy] = Math.max(dp[index + 1][0], prices[index]);
                }
            }
        }

        int profit = dp[0][1];
        return Math.max(profit, 0);
    }
}
