class Solution {

    // [1, 1, 2, 8]
    // [48, 24, 6,1]
    // [48, 24, 12, 8]
    // -------------------------------------------------------
    // [1, -1, 0, 0, 0]
    // [0, 6, 6, 3, 1]
    // [0, -6, 0, 0, 0]
    public int[] productExceptSelf(int[] nums) {
        int[] forward = new int[nums.length];
        int[] backward = new int[nums.length];

        forward[0] = 1;
        for (int i = 1; i < nums.length; i++) {
            forward[i] = forward[i - 1] * nums[i - 1];
        }

        backward[nums.length - 1] = 1;
        for (int j = nums.length - 2; j >= 0; j--) {
            backward[j] = backward[j + 1] * nums[j + 1];
        }

        for (int i = 0; i < nums.length; i++) {
            forward[i] *= backward[i];
        }
        return forward;
    }
}  
