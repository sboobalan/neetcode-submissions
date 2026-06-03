class Solution {

    private int func(int index1, int index2, int m, int n, int[][] dp) {
        if (index1 == 0 && index2 == 0) return 1;
        if (index1 < 0 || index2 < 0) return 0;
        if (dp[index1][index2] != -1) return dp[index1][index2];
        return dp[index1][index2] = func(index1 - 1, index2, m, n, dp) + 
                                    func(index1, index2 - 1, m, n, dp);
    }

    public int uniquePaths(int m, int n) {
        int[] prev = new int[n];
        int[] curr = new int[n];

        for (int i = 0; i < n; i++) {
            prev[i] = 1;
        }

        for (int index1 = 1; index1 < m; index1++) {
            curr[0] = 1;
            for (int index2 = 1; index2 < n; index2++) {
                curr[index2] = prev[index2] + curr[index2 - 1];
            }
            prev = curr;
        }

        return prev[n - 1];
    }
}
