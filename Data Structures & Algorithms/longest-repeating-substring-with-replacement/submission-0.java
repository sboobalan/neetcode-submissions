class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, right = 0, result = 1, maxFreq = Integer.MIN_VALUE;
        int[] freq = new int[26];

        while (right < s.length()) {
            int charIndex = s.charAt(right) - 'A';
            freq[charIndex]++;
            maxFreq = Math.max(maxFreq, freq[charIndex]);

            while ((right - left + 1) - maxFreq > k) {
                int leftCharIndex = s.charAt(left) - 'A';
                freq[leftCharIndex]--;
                left++;
            }

            result = Math.max(result, right - left + 1);

            right++;
        }

        return result;
    }
}
