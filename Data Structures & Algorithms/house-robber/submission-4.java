class Solution {

    private int func(int index, int[] nums, int[] dp) {

        if (index < 0) {
            return 0;
        }

        if (dp[index] != -1) return dp[index];
        int pick = nums[index] + func(index - 2, nums, dp);
        int notPick = func(index - 1, nums, dp);
        return dp[index] = Math.max(pick, notPick);
    }

    public int rob(int[] nums) {
        int prev2 = nums[0];
        if (nums.length == 1) {
            return prev2;
        }
        int prev1 = Math.max(nums[1], prev2);
        int curr = 0;

        for (int index = 2; index < nums.length; index++) {
            curr = Math.max(nums[index] + prev2, prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
