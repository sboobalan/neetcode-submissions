class Solution {

    private int func(int index, int target, int[] coins) {
        if (target == 0) {
            return 0;
        }
        if (index == 0) {
            if (target % coins[index] == 0) {
                return target / coins[index];
            } else {
                return Integer.MAX_VALUE - 1;
            }
        }

        int pick = Integer.MAX_VALUE - 1;
        if (target >= coins[index])
            pick = 1 + func(index, target - coins[index], coins);
        int notPick = 0 + func(index - 1, target, coins);
        return Math.min(pick, notPick); 
    }

    public int coinChange(int[] coins, int amount) {
        int ans = func(coins.length - 1, amount, coins);
        if (ans == Integer.MAX_VALUE - 1) return -1;
        return ans;
    }
}
