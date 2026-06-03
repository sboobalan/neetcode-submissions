class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, right = 0, result = 0;
        Map<Character, Integer> charIndex = new HashMap<>();

        while (right < s.length()) {
            char curr = s.charAt(right);
            if (charIndex.containsKey(curr)) {
                left = Math.max(left, charIndex.get(curr) + 1);
            }
            charIndex.put(curr, right);
            result = Math.max(result, right - left + 1);
            right++;
        }

        return result;
    }
}
