class Solution {

    private int dfs(int[] nums, int index, boolean picked) {
        if (index == 0) {
            return picked ? Math.max(nums[0], 0) : nums[0];
        }
        if (picked) {
            return Math.max(0, nums[index] + dfs(nums, index - 1, true));
        }
        return Math.max(dfs(nums, index - 1, false), 
                                nums[index] + dfs(nums, index - 1, true));
    }

    public int maxSubArray(int[] nums) {
        return dfs(nums, nums.length - 1, false);
    }
}
