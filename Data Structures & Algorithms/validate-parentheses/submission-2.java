class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put('{', '}');
        map.put('(', ')');
        map.put('[', ']');
        int index = 0;

        Set<Character> keySet = map.keySet();
        while (index < s.length()) {
            char ch = s.charAt(index++);
            if (keySet.contains(ch)) {
                stack.push(ch);
            } else {
                if (stack.size() == 0) return false;
                char pop = stack.peek();
                if (map.getOrDefault(pop, ' ') != ch) {
                    return false;
                }
                stack.pop();
            }
        }

        return stack.size() == 0;
        
    }
}
