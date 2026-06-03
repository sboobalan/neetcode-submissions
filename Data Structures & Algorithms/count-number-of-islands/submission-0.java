class Solution {

    private void dfs(int i, int j, int[][] vis, char[][] grid) {
        vis[i][j] = 1;

        int[] row = new int[]{-1, 0, 1, 0};
        int[] col = new int[]{0, 1, 0, -1};

        for (int k = 0; k < row.length; k++) {
            int delrow = i + row[k];
            int delcol = j + col[k];

            if (delrow >= 0 && delrow < grid.length && delcol >= 0 && delcol < grid[0].length
                && grid[delrow][delcol] == '1' && vis[delrow][delcol] == 0) {
                    dfs(delrow, delcol, vis, grid);
                }
        }
    }

    public int numIslands(char[][] grid) {
        int[][] vis = new int[grid.length][grid[0].length];
        int result = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1' && vis[i][j] == 0) {
                    dfs(i, j, vis, grid);
                    result++;
                }
            }
        }

        return result;
    }
}
