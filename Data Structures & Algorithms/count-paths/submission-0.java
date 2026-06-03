class Solution {

    private int func(int index1, int index2, int m, int n) {
        if (index1 == 0 && index2 == 0) return 1;
        if (index1 < 0 || index2 < 0) return 0;
        return func(index1 - 1, index2, m, n) + func(index1, index2 - 1, m, n);
    }

    public int uniquePaths(int m, int n) {
        return func(m - 1, n - 1, m, n);
    }
}
