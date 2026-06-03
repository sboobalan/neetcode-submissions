class Solution {

    // using expansion from center
    public String longestPalindrome(String s) {
        int maxLen = 1, maxInd = 0;
        int l, r;

        for (int i = 0; i < s.length(); i++) {
            l = i; r = i;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > maxLen) {
                    maxLen = r - l + 1;
                    maxInd = l;
                }
                l--;
                r++;
            }

            l = i; r = i + 1;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > maxLen) {
                    maxLen = r - l + 1;
                    maxInd = l;
                }
                l--;
                r++;
            }
        }
        return s.substring(maxInd, maxInd + maxLen);
    }
}
