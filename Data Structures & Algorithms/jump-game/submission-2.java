class Solution {

    private boolean func(int index, int[] nums, int[] dp) {
        if (index >= nums.length - 1) {
            return true;
        }
        if (nums[index] == 0) {
            return false;
        }
        if (dp[index] != -1) return dp[index] == 1;
        
        for (int i = 1; i <= nums[index]; i++) {
            if (func(index + i, nums, dp)) {
                dp[index] = 1;
                return true;
            }
        }
        dp[index] = 0;
        return false;
    }

    public boolean canJump(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return func(0, nums, dp);
    }
}
