class Solution {

    private int dfs(int index, String s, int[] dp) {
        if (index == s.length()) {
            return 1;
        }
        if (s.charAt(index) == '0') {
            return 0;
        }
        if (dp[index] != -1) {
            return dp[index];
        }
        int result = dfs(index + 1, s, dp);
        if (index < s.length() - 1) {
            if ((s.charAt(index) == '1') || 
                (s.charAt(index) == '2' && s.charAt(index + 1) < '7')) {
                    result += dfs(index + 2, s, dp);
                }
        }
        return dp[index] = result;
    }

    public int numDecodings(String s) {
        int[] dp = new int[s.length() + 1];
        dp[s.length()] = 1;

        for (int index = s.length() - 1; index >= 0; index--) {
            if (s.charAt(index) == '0') {
                dp[index] = 0;
            } else {
                dp[index] = dp[index + 1];
            }
            if (index < s.length() - 1) {
                if ((s.charAt(index) == '1') || 
                    (s.charAt(index) == '2' && s.charAt(index + 1) < '7')) {
                        dp[index] += dp[index + 2];
                    }
            }

        }

        return dp[0];
    }
}
