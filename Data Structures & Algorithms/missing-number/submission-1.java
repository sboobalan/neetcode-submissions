class Solution {
    public int missingNumber(int[] nums) {
        int index = 1, sum = 0, actual = 0;

        for (int num : nums) {
            actual += num;
            sum += index++;
        }
        return sum - actual;
    }
}
