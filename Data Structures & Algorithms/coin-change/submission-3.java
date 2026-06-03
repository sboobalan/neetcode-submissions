class Solution {

    private int func(int index, int target, int[] coins, int[][] dp) {
        if (target == 0) {
            return 0;
        }
        if (index == 0) {
            if (target % coins[index] == 0) {
                return target / coins[index];
            } else {
                return Integer.MAX_VALUE - 1;
            }
        }

        if (dp[index][target] != -1) return dp[index][target];

        int pick = Integer.MAX_VALUE - 1;
        if (target >= coins[index])
            pick = 1 + func(index, target - coins[index], coins, dp);
        int notPick = 0 + func(index - 1, target, coins, dp);
        return dp[index][target] = Math.min(pick, notPick); 
    }

    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[coins.length][amount + 1];

        for (int[] row : dp) Arrays.fill(row, -1);

        int ans = func(coins.length - 1, amount, coins, dp);
        if (ans == Integer.MAX_VALUE - 1) return -1;
        return ans;
    }
}
