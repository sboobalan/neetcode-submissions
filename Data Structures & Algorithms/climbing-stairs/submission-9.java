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
        dp[1] = 1;
        int prev1 = 1, prev2 = 1, curr = 0;

        for (int target = 2; target <= n; target++) {
            curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}
