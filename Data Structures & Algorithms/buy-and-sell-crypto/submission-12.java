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
        int prevNotBuy = 0, prevBuy = 0, currNotBuy = 0, currBuy = 0;

        prevBuy = Integer.MIN_VALUE;
        prevNotBuy = prices[prices.length - 1];
 
        for (int index = prices.length - 2; index >= 0; index--) {
            currNotBuy = Math.max(prevNotBuy, prices[index]);
            currBuy = Math.max(prevBuy, -prices[index] + prevNotBuy);
            prevBuy = currBuy;
            prevNotBuy = currNotBuy;
        }

        return Math.max(prevBuy, 0);
    }
}
