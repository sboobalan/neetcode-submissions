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
        int prev1 = 1, prev2 = 1, curr = 0;

        for (int index = 2; index <= n; index++) {
            curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}
