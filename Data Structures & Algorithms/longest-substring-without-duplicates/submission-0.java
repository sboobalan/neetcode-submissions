class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int start = 0, result = 0;

        for (int end = 0; end < s.length(); end++) {
            char curr = s.charAt(end);
            map.put(curr, map.getOrDefault(curr, 0) + 1);

            while (map.get(curr) > 1) {
                char startChar = s.charAt(start++);
                map.put(startChar, map.getOrDefault(startChar, 0) - 1);
            }
            result = Math.max(result, end - start + 1);
        }

        return result;
    }
}
