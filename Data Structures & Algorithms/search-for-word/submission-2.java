class Solution {

    private boolean dfs(char[][] board, String word, int wordIndex, 
                            int index1, int index2, int[][] vis) {

        if (wordIndex == word.length()) {
            return true;
        }
        int m = board.length;
        int n = board[0].length;
        int[] row = new int[] {-1, 0, 1, 0};
        int[] col = new int[] {0, 1, 0, -1};

        for (int i = 0; i < 4; i++) {
            int delrow = index1 + row[i];
            int delcol = index2 + col[i];

            if (delrow >= 0 && delrow < m && delcol >= 0 && delcol < n 
                && vis[delrow][delcol] == 0 
                && board[delrow][delcol] == word.charAt(wordIndex)) {
                vis[delrow][delcol] = 1;
                if (dfs(board, word, wordIndex + 1, delrow, delcol, vis)) {
                    return true;
                }
                vis[delrow][delcol] = 0;
            }
        }
        return false;
    }

    private boolean findWord(char[][] board, String word, int[][] vis) {
        for (int i = 0; i < board.length; i++) {
            for (int j= 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    for (int[] row : vis) {
                        Arrays.fill(row, 0);
                    }
                    vis[i][j] = 1;
                    if (dfs(board, word, 1, i, j, vis)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean exist(char[][] board, String word) {
        int[][] vis = new int[board.length][board[0].length];
        return findWord(board, word, vis);
    }
}
