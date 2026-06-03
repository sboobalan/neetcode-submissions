class Solution {

    private int func(int index, int[] dp) {
        if (index == 0) {
            return 1;
        }
        if (index < 0) {
            return 0;
        }
        if (dp[index] != -1) return dp[index];
        return dp[index] = func(index - 1, dp) + func(index - 2, dp);
    }

    public int climbStairs(int n) {
        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = 1;
        for (int index = 2; index <= n; index++) {
            dp[index] = dp[index - 1] + dp[index - 2];
        }

        return dp[n];
    }
}
