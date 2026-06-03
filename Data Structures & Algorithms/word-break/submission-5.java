class Solution {

    private boolean dfs(String s, Set<String> wordSet, int i, int[] dp, int maxLength) {
        if (i == s.length()) {
            return true;
        }

        if (dp[i] != -1) return dp[i] == 1;

        for (int j = i; j < Math.min(i + maxLength, s.length()); j++) {
            if (wordSet.contains(s.substring(i, j + 1))) {
                if (dfs(s, wordSet, j + 1, dp, maxLength)) {
                    dp[i] = 1;
                    return true;
                }
            }
        }
        dp[i] = 0;
        return false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);
        int maxLength = 0;

        for (int i = 0; i < wordDict.size(); i++) {
            maxLength = Math.max(maxLength, wordDict.get(i).length());
        }

        return dfs(s, wordSet, 0, dp, maxLength);
    }
}
