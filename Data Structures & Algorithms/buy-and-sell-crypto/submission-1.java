class Solution {

    private int f(int[] prices, int buy, int index, int[][] dp) {

        if (index == prices.length - 1) {
            if (buy == 1) {
                return Integer.MIN_VALUE;
            } else {
                return prices[index];
            }
        }
        if (dp[buy][index] != -1) return dp[buy][index];
        if (buy == 1) {
            return dp[buy][index] = Math.max(-prices[index] + f(prices, 0, index + 1, dp), 
                    f(prices, 1, index + 1, dp));
        } else {
            return dp[buy][index] = Math.max(prices[index], f(prices, 0, index + 1, dp));
        }
    }

    public int maxProfit(int[] prices) {
        int[][] dp = new int[2][prices.length];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int profit = f(prices, 1, 0, dp);
        return profit < 0 ? 0 : profit;
    }
}
