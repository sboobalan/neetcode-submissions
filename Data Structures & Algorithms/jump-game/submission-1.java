class Solution {

    private boolean func(int index, int[] nums) {
        if (index >= nums.length - 1) {
            return true;
        }
        if (nums[index] == 0) {
            return false;
        }
        
        for (int i = 1; i <= nums[index]; i++) {
            if (func(index + i, nums)) {
                return true;
            }
        }
        return false;
    }

    public boolean canJump(int[] nums) {
        return func(0, nums);
    }
}
