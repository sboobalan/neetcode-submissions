class Solution {
    private boolean isAlphaNumeric(char ch) {
        return (ch >= 'A' && ch <= 'Z') ||
            (ch >= 'a' && ch <= 'z') || 
            (ch >= '0' && ch <= '9');
    }

    private char convertToLowerCase(char ch) {
        int diff = 'a' - 'A';
        return (char) ((int) ch + diff);
    }

    public boolean isPalindrome(String s) {
        int start = 0, end = s.length() - 1;

        while (start < end) {
            while (start < end && !isAlphaNumeric(s.charAt(start))) {
                start++;
            }
            while (start < end && !isAlphaNumeric(s.charAt(end))) {
                end--;
            }
            if (start > end) {
                return false;
            }

            char startChar = s.charAt(start);
            char endChar = s.charAt(end);
            if (startChar >= 'A' && startChar <= 'Z') {
                startChar = convertToLowerCase(startChar);
            }
            if (endChar >= 'A' && endChar <= 'Z') {
                endChar = convertToLowerCase(endChar);
            }

            if (startChar != endChar) return false;
            start++;
            end--;
        }

        return true;
    }
}
