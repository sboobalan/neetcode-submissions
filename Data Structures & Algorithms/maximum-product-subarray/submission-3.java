class Solution {
    public int maxProduct(int[] nums) {

        int prefix = 1, suffix = 1, n = nums.length, result = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            prefix *= nums[i];
            suffix *= nums[n - i - 1];
            result = Math.max(result, 
                        Math.max(nums[i], 
                            Math.max(prefix, suffix)
                        )
                    );
        }
        return result;
    }
}
