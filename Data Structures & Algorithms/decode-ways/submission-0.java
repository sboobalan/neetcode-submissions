class Solution {

    private int func(int index, String s) {
        if (index == s.length()) return 1;
        if (s.charAt(index) == '0') return 0;

        int result = func(index + 1, s);
        if (index < s.length() - 1 && (s.charAt(index) == '1' 
            || (s.charAt(index) == '2' && s.charAt(index + 1) < '7'))) {
                result += func(index + 2, s);
            }
        return result;
    }

    public int numDecodings(String s) {
        return func(0, s);
    }
}
