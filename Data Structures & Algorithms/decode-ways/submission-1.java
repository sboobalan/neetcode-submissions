class Solution {

    private int func(int index, String s, int[] dp) {
        if (index == s.length()) return 1;
        if (s.charAt(index) == '0') return 0;

        if (dp[index] != -1) return dp[index];
        int result = func(index + 1, s, dp);
        if (index < s.length() - 1 && (s.charAt(index) == '1' 
            || (s.charAt(index) == '2' && s.charAt(index + 1) < '7'))) {
                result += func(index + 2, s, dp);
            }
        return dp[index] = result;
    }

    public int numDecodings(String s) {
        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);
        return func(0, s, dp);
    }
}
