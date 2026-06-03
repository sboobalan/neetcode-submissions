class Solution {
    private void dfs(int index1, int index2, int[][] heights, int[][] ocean) {
        ocean[index1][index2] = 1;

        int[] row = new int[]{0, 1, 0, -1};
        int[] col = new int[]{-1, 0, 1, 0};

        for (int i = 0; i < 4; i++) {
            int delrow = row[i] + index1;
            int delcol = col[i] + index2;

            if (delrow >= 0 && delrow < heights.length && delcol >= 0 && 
                delcol < heights[0].length && ocean[delrow][delcol] != 1
                && heights[delrow][delcol] >= heights[index1][index2]) {
                    dfs(delrow, delcol, heights, ocean);
                }
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();

        int[][] pacific = new int[heights.length][heights[0].length];
        int[][] atlantic = new int[heights.length][heights[0].length];

        for (int i = 0; i < heights.length; i++) {
            Arrays.fill(pacific[i], -1);
            Arrays.fill(atlantic[i], -1);
        }

        for (int i = 0; i < heights.length; i++) {
            dfs(i, 0, heights, pacific);
            dfs(i, heights[0].length - 1, heights, atlantic);
        }

        for (int i = 0; i < heights[0].length; i++) {
            dfs(0, i, heights, pacific);
            dfs(heights.length - 1, i, heights, atlantic);
        }

        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if (pacific[i][j] == 1 && atlantic[i][j] == 1) {
                    result.add(List.of(i, j));
                }
            }
        }

        return result;
        
    }
}
