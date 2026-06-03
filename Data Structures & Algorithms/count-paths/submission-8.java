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
        int[][] traversedPath = new int[m][n];

        for (int i = 0; i < m; i++) {
            Arrays.fill(traversedPath[i], 1);
        }

        for (int index1 = 1; index1 < m; index1++) {
            for (int index2 = 1; index2 < n; index2++) {
                traversedPath[index1][index2] = 
            traversedPath[index1 - 1][index2] + traversedPath[index1][index2 - 1];
            }
        }

        return traversedPath[m - 1][n - 1];
    }
}
