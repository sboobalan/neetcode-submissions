class Trie {
    private Trie[] nodes = new Trie[26];
    private boolean end = false;

    public boolean isEnd() {
        return end;
    }

    public void setEnd(boolean value) {
        end = value;
    }

    public boolean containsChar(char ch) {
        return nodes[ch - 'a'] != null;
    }

    public Trie getChar(char ch) {
        return nodes[ch - 'a'];
    }

    public Trie addChar(char ch) {
        if (nodes[ch - 'a'] == null) {
            nodes[ch - 'a'] = new Trie();
        }
        return nodes[ch - 'a'];
    }

    public Trie[] getAllNodes() {
        return nodes;
    }
}

class WordDictionary {

    private Trie root;

    public WordDictionary() {
        root = new Trie();
    }

    public void addWord(String word) {
        Trie node = root;
        for (char ch : word.toCharArray()) {
            node = node.addChar(ch);
        }
        node.setEnd(true);
    }

    private boolean search(String word, int index, Trie node) {
        if (node == null) return false;
        char[] charArray = word.toCharArray();

        for (int i = index; i < charArray.length; i++) {
            char curr = charArray[i];
            if (curr != '.') {
                node = node.getChar(curr);
                if (node == null) {
                    return false;
                }
            } else {
                Trie[] nodes = node.getAllNodes();
                for (Trie child : nodes) {
                    if (child != null && search(word, i + 1, child)) {
                        return true;
                    }
                }
                return false;

            }
        }
        return node.isEnd();
    }

    public boolean search(String word) {
        if (word == null) return false;
        Trie node = root;
        return search(word, 0, root);

    }
}
