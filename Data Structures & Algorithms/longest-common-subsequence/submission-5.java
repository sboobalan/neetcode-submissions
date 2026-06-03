class Solution {

    private int func(int index1, int index2, String text1, String text2, int[][] dp) {

        if (index1 == 0 && index2 == 0) {
            if (text1.charAt(index1) == text2.charAt(index2)) {
                return 1;
            } else {
                return 0;
            }
        }
        if (index1 < 0 || index2 < 0) return 0;

        if (dp[index1][index2] != -1) return dp[index1][index2];

        if (text1.charAt(index1) == text2.charAt(index2)) {
            return dp[index1][index2] = 1 + func(index1 - 1, index2 - 1, text1, text2, dp); 
        }
        return dp[index1][index2] = Math.max(func(index1 - 1, index2, text1, text2, dp), 
                        func(index1, index2 - 1, text1, text2, dp));
    }

    public int longestCommonSubsequence(String text1, String text2) {
        int[] prev = new int[text2.length() + 1];

        for (int index1 = 1; index1 < text1.length() + 1; index1++) {
            int[] curr = new int[text2.length() + 1];
            for (int index2 = 1; index2 < text2.length() + 1; index2++) {
                if (text1.charAt(index1 - 1) == text2.charAt(index2 - 1)) {
                    curr[index2] = 1 + prev[index2 - 1];
                } else {
                    curr[index2] = Math.max(prev[index2], curr[index2 - 1]);
                }
            }
            prev = curr;
        }
        return prev[text2.length()];
    }
}
