class Solution {

    public int maxProfit(int[] prices) {
        int prevBuy, prevSell;
        int currBuy, currSell;

        prevSell = prices[prices.length - 1];
        prevBuy = Integer.MIN_VALUE;

        for (int index = prices.length - 2; index >= 0; index--) {

            currBuy = Math.max(-prices[index] + prevSell, prevBuy);
            currSell = Math.max(prices[index], prevSell);
            prevBuy = currBuy;
            prevSell = currSell;

        } 

        return prevBuy < 0 ? 0 : prevBuy;
    }
}
