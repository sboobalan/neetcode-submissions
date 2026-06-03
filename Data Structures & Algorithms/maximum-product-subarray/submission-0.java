class Solution {
    public int maxProduct(int[] nums) {
        int result = Integer.MIN_VALUE;
        int currMax = 1, currMin = 1;
        for (int num : nums) {
            int tmp = num * currMax;
            currMax = Math.max(Math.max(tmp, num * currMin), num);
            currMin = Math.min(Math.min(tmp, num * currMin), num);
            result = Math.max(result, currMax);
        }

        return result;
    }
}
