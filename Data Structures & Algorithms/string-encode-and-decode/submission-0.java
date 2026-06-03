class Solution {

    private static final String DELIMITER = "||";

    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String str : strs) {
            builder.append(str).append(DELIMITER);
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
        List<String> output = new ArrayList<>();
        int left = 0, right = 0;

        while (right < str.length()) {
            if (str.charAt(right) == '|' && str.charAt(right + 1) == '|') {
                output.add(str.substring(left, right));
                left = right + 2;
                right = left;
            } else {
                right++;
            }
        }

        return output;
    }
}
