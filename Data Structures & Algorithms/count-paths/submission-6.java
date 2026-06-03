class Solution {

    private int traverse(int index1, int index2, int m, int n) {
        if (index1 == m - 1 && index2 == n - 1) return 1;

        if (index1 >= m || index2 >= n) return 0;

        return traverse(index1 + 1, index2, m, n) 
            + traverse(index1, index2 + 1, m, n);
    }

    public int uniquePaths(int m, int n) {
        return traverse(0, 0, m, n);
    }
}
