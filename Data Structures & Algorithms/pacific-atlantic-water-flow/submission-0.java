class Solution {

    private void dfs(int r, int c, int[][] ocean, int[][] heights) {
        ocean[r][c] = 1;

        int[] row = new int[]{-1, 0, 1, 0};
        int[] col = new int[]{0, 1, 0, -1};
        for (int i = 0; i < 4; i++) {
            int delrow = r + row[i];
            int delcol = c + col[i];
            if (delrow >= 0 && delrow < heights.length && delcol >= 0 
                && delcol < heights[0].length && ocean[delrow][delcol] == 0 
                && heights[delrow][delcol] >= heights[r][c]) {
                    dfs(delrow, delcol, ocean, heights);
                }
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int[][] pacific = new int[heights.length][heights[0].length];
        int[][] atlantic = new int[heights.length][heights[0].length];
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < heights[0].length; i++) {
            dfs(0, i, pacific, heights);
            dfs(heights.length - 1, i, atlantic, heights);
        }

        for (int i = 0; i < heights.length; i++) {
            dfs(i, 0, pacific, heights);
            dfs(i, heights[0].length - 1, atlantic, heights);
        }

        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if (pacific[i][j] == 1 && atlantic[i][j] == 1) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }
}
