class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put('{', '}');
        map.put('(', ')');
        map.put('[', ']');
        int index = 0;

        while (index < s.length()) {
            char ch = s.charAt(index++);
            if (map.containsKey(ch)) {
                stack.push(ch);
            } else {
                if (stack.size() != 0 && map.getOrDefault(stack.peek(), ' ') == ch) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }

        return stack.size() == 0;
        
    }
}
