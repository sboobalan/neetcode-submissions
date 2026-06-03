class Solution {

    private int func(int target, int[] dp) {
        if (target == 0) {
            return 1;
        }
        if (dp[target] != -1) return dp[target];
        int val = func(target - 1, dp);
        if (target > 1) {
            val += func(target - 2, dp);
        }
        return dp[target] = val;
    }

    public int climbStairs(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int target = 1; target <= n; target++) {
            dp[target] = target > 1 ? dp[target - 1] + dp[target - 2] : dp[target - 1];
        }

        return dp[n];
    }
}
