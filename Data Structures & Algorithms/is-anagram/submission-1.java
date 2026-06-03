class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) return false;

        int[] freq = new int[26];
        int counter = 0;

        for (char curr : s.toCharArray()) {
            if (freq[curr - 'a'] == 0) counter++;
            freq[curr - 'a']++;
        }

        for (char curr : t.toCharArray()) {
            freq[curr - 'a']--;
            if (freq[curr - 'a'] == 0) counter--;
        }

        return counter == 0;
    }
}
