class Solution {

    public String minWindow(String s, String t) {

        if (t.isEmpty()) return "";

        HashMap<Character, Integer> tfreq = new HashMap<>();
        HashMap<Character, Integer> sfreq = new HashMap<>();

        for (char curr : t.toCharArray()) {
            tfreq.put(curr, tfreq.getOrDefault(curr, 0) + 1);
        }

        int have = 0, need = tfreq.size(), left = 0;
        int resultLength = Integer.MAX_VALUE;
        int minLeft = -1, minRight = -1;

        for (int right = 0; right < s.length(); right++) {
            char curr = s.charAt(right);
            sfreq.put(curr, sfreq.getOrDefault(curr, 0) + 1);

            if (tfreq.containsKey(curr) && tfreq.get(curr) == sfreq.get(curr)) {
                have++;
            }

            while (have == need) {
                if (resultLength > (right - left + 1)) {
                    resultLength = right - left + 1;
                    minLeft = left;
                    minRight = right;
                }
                char leftChar = s.charAt(left);
                sfreq.put(leftChar, sfreq.get(leftChar) - 1);
                if (tfreq.containsKey(leftChar) && sfreq.get(leftChar) < tfreq.get(leftChar)) {
                    have--;
                }
                left++;
            }
        }

        return resultLength == Integer.MAX_VALUE ? "" : s.substring(minLeft, minRight + 1);
        
    }
}
