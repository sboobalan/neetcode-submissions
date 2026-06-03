class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            int[] freq = new int[26];
            for (char curr : str.toCharArray()) {
                freq[curr - 'a'] += 1;
            }

            String freqString = Arrays.toString(freq);
            List<String> list = map.getOrDefault(freqString, new ArrayList<>());
            list.add(str);
            map.put(freqString, list);
        }
        return new ArrayList<>(map.values());
    }
}
