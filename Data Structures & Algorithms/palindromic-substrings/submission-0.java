class Solution {

    private int countPalindrome(String s, int startIndex, int endIndex) {
        int result = 0;
        while (startIndex >= 0 && endIndex < s.length() &&
                s.charAt(startIndex) == s.charAt(endIndex)) {
            startIndex--;
            endIndex++;
            result++;
        }
        return result;
    }

    public int countSubstrings(String s) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            result += countPalindrome(s, i, i);
            result += countPalindrome(s, i, i + 1);
        }
        return result;
    }
}
