class Solution {

    // [4,2,4,1,2,3,6,7]
    // [4,2,4,1,6,7]

    private int func(int index, int lastPickedIndex, int[] nums) {

        if (index < 0) {
            return 0;
        }
        int pick = 0;
        if (lastPickedIndex == -1 || nums[lastPickedIndex] > nums[index]) {
            pick = 1 + func(index - 1, index, nums);
        }
        int notPick = func(index - 1, lastPickedIndex, nums);
        return Math.max(pick, notPick);
    }

    public int lengthOfLIS(int[] nums) {
        return func(nums.length - 1, -1, nums);        
    }
}
