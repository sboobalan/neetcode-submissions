class Solution {

    private int dfs(int[] nums, int index, int picked, int[][] dp) {
        if (index == 0) {
            return picked == 1 ? Math.max(nums[0], 0) : nums[0];
        }
        if (dp[picked][index] != -1) {
            return dp[picked][index];
        }
        if (picked == 1) {
            return dp[picked][index] = Math.max(0, nums[index] + dfs(nums, index - 1, 1, dp));
        }
        return dp[picked][index] = Math.max(dfs(nums, index - 1, 0, dp), 
                                nums[index] + dfs(nums, index - 1, 1, dp));
    }

    public int maxSubArray(int[] nums) {
        int[][] dp = new int[2][nums.length];
        
        dp[0][0] = nums[0];
        dp[1][0] = Math.max(nums[0], 0);

        for (int index = 1; index < nums.length; index++) {
            dp[0][index] = Math.max(dp[0][index - 1], nums[index] + dp[1][index - 1]);
            dp[1][index] = Math.max(0, nums[index] + dp[1][index - 1]);
        }

        return dp[0][nums.length - 1];
    }
}
