class Solution {

    private int traverse(int index1, int index2, int m, int n, int[][] traversedPath) {
        if (index1 == m - 1 && index2 == n - 1) return 1;

        if (index1 >= m || index2 >= n) return 0;

        if (traversedPath[index1][index2] != -1) return traversedPath[index1][index2];

        return traversedPath[index1][index2] = 
            traverse(index1 + 1, index2, m, n, traversedPath) 
            + traverse(index1, index2 + 1, m, n, traversedPath);
    }

    public int uniquePaths(int m, int n) {
        int[] prev = new int[n];
        int[] curr = new int[n];

        Arrays.fill(prev, 1);
        Arrays.fill(curr, 1);

        for (int index1 = 1; index1 < m; index1++) {
            for (int index2 = 1; index2 < n; index2++) {
                curr[index2] = prev[index2] + curr[index2 - 1];
                prev = curr;
            }
        }

        return prev[n - 1];
    }
}
