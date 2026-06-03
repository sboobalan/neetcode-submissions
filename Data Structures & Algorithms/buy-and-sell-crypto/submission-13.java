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
        int prevSell = prices[prices.length - 1], prevBuy = Integer.MIN_VALUE;
        int currSell = 0, currBuy = 0;

        for (int index = prices.length - 2; index >= 0; index--) {
            currSell = Math.max(prevSell, prices[index]);
            currBuy = Math.max(prevBuy, -prices[index] + prevSell);
            prevBuy = currBuy;
            prevSell = currSell;
        }

        return Math.max(prevBuy, 0);
    }
}
