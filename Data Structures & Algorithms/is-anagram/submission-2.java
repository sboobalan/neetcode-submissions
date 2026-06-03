class Solution {
    public boolean isAnagram(String s, String t) {
        int[] sFreq = new int[26];
        int[] tFreq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            sFreq[curr - 'a']++;
        }

        for (int i = 0; i < t.length(); i++) {
            char curr = t.charAt(i);
            tFreq[curr - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (sFreq[i] != tFreq[i]) {
                return false;
            }
        }

        return true;

    }
}
