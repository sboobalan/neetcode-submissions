class Solution {
    public int maxSubArray(int[] nums) {
        int start = 0, end = 0, result = Integer.MIN_VALUE, currSum = 0;

        while (end < nums.length) {
            currSum += nums[end];
            result = Math.max(result, currSum);

            if (currSum < 0) {
                end++;
                start = end;
                currSum = 0;
            } else {
                end++;
            }
        }
        return result;
    }
}
