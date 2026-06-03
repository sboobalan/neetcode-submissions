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
        int[] prev = new int[2];
        int[] curr = new int[2];

        prev[1] = Integer.MIN_VALUE;
        prev[0] = prices[prices.length - 1];
 
        for (int index = prices.length - 2; index >= 0; index--) {
            curr[0] = Math.max(prev[0], prices[index]);

            curr[1] = Math.max(prev[1], 
                                -prices[index] + prev[0]);
            prev = curr;
        }

        return Math.max(prev[1], 0);
    }
}
