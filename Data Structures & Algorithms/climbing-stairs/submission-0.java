class Solution {

    private int func(int index) {
        if (index == 0) {
            return 1;
        }
        if (index < 0) {
            return 0;
        }
        return func(index - 1) + func(index - 2);
    }

    public int climbStairs(int n) {
        return func(n);
    }
}
