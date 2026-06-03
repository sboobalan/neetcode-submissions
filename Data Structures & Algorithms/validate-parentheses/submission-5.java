class Solution {
    public boolean isValid(String s) {
        Set<Character> openings = Set.of('(', '{', '[');
        Stack<Character> st = new Stack<>();

        for (Character curr : s.toCharArray()) {
            if (openings.contains(curr)) {
                st.push(curr);
            } else {
                if (!st.empty()) {
                    Character popped = st.pop();
                    if ((curr == ')' && popped != '(') || 
                        (curr == '}' && popped != '{') ||
                          (curr == ']' && popped != '[')) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return st.empty();
    }
}
