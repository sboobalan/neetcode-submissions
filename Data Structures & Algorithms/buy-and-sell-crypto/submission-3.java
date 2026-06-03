class Solution {

    public int maxProfit(int[] prices) {
        int[] prev = new int[2];
        int[] curr = new int[2];

        prev[0] = prices[prices.length - 1];
        prev[1] = Integer.MIN_VALUE;

        for (int index = prices.length - 2; index >= 0; index--) {

            curr[1] = Math.max(-prices[index] + prev[0], prev[1]);
            curr[0] = Math.max(prices[index], prev[0]);
            prev = curr;

        } 

        return prev[1] < 0 ? 0 : prev[1];
    }
}
