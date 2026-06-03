class Solution {

    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];

        dp[prices.length - 1][0] = prices[prices.length - 1];
        dp[prices.length - 1][1] = Integer.MIN_VALUE;

        for (int index = prices.length - 2; index >= 0; index--) {
            for (int buy = 1; buy >= 0; buy--) {
                if (buy == 1) {
                    dp[index][buy] = Math.max(-prices[index] + dp[index + 1][0], 
                            dp[index + 1][1]);
                } else {
                    dp[index][buy] = Math.max(prices[index], dp[index + 1][0]);
                }
            }
        } 

        return dp[0][1] < 0 ? 0 : dp[0][1];
    }
}
