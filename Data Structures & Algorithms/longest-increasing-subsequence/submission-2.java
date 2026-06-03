class Solution {

    // [4,2,4,1,2,3,6,7]
    // [4,2,4,1,6,7]

    private int func(int index, int lastPickedIndex, int[] nums, int[][] dp) {

        if (index < 0) {
            return 0;
        }
        if (dp[index][lastPickedIndex + 1] != -1) return dp[index][lastPickedIndex + 1];
        int pick = 0;
        if (lastPickedIndex == -1 || nums[lastPickedIndex] > nums[index]) {
            pick = 1 + func(index - 1, index, nums, dp);
        }
        int notPick = func(index - 1, lastPickedIndex, nums, dp);
        return dp[index][lastPickedIndex + 1] = Math.max(pick, notPick);
    }

    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return func(nums.length - 1, -1, nums, dp);
    }
}
