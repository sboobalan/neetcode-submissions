class Solution {

    private boolean dfs(int i, int j, int index, String word, char[][] board, int[][] vis) {
        if (index == word.length()) return true;
        int m = board.length;
        int n = board[0].length;
        int[] row = new int[] {-1, 0, 1, 0};
        int[] col = new int[] {0, 1, 0, -1};

        for (int k = 0; k < 4; k++) {
            int delrow = i + row[k];
            int delcol = j + col[k];

            System.out.println("delrow - " + delrow + " delcol - " + delcol);
            System.out.println("char - " + word.charAt(index));
            if (delrow >= 0 && delrow < m && delcol >= 0 && delcol < n) {
                System.out.println("vis - " + vis[delrow][delcol]);
                System.out.println("board - " + board[delrow][delcol]);
            }

            if (delrow >= 0 && delrow < m && delcol >= 0 && delcol < n && 
                vis[delrow][delcol] == 0 && board[delrow][delcol] == word.charAt(index)) {
                vis[delrow][delcol] = 1;
                if (dfs(delrow, delcol, index + 1, word, board, vis)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean findWord(char[][] board, String word, int[][] vis) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    for (int[] row : vis) {
                        Arrays.fill(row, 0);
                    }
                    vis[i][j] = 1;
                    if (dfs(i, j, 1, word, board, vis)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public List<String> findWords(char[][] board, String[] words) {
        int m = board.length;
        int n = board[0].length;
        int[][] vis = new int[m][n];
        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (findWord(board, word, vis)) {
                result.add(word);
            }
        }

        return result;
    }
}
