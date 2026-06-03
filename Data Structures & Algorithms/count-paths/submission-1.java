class Solution {

    private int func(int index1, int index2, int m, int n, int[][] dp) {
        if (index1 == 0 && index2 == 0) return 1;
        if (index1 < 0 || index2 < 0) return 0;
        if (dp[index1][index2] != -1) return dp[index1][index2];
        return dp[index1][index2] = func(index1 - 1, index2, m, n, dp) + 
                                    func(index1, index2 - 1, m, n, dp);
    }

    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int[] row : dp) Arrays.fill(row, -1);
        return func(m - 1, n - 1, m, n, dp);
    }
}
