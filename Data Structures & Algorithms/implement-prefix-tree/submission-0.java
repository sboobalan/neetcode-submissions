class Trie {
    private Trie[] node = new Trie[26];
    private boolean end = false;

    public boolean isEnd() {
        return this.end;
    }

    public void setEnd() {
        this.end = true;
    }

    public boolean containsChar(char ch) {
        return this.node[ch - 'a'] != null;
    }

    public Trie getChar(char ch) {
        return this.node[ch - 'a'];
    }

    public void setChar(char ch) {
        this.node[ch - 'a'] = new Trie();
    }
}

class PrefixTree {

    private Trie root;

    public PrefixTree() {
        this.root = new Trie();
    }

    public void insert(String word) {
        Trie node = root;
        for (char curr : word.toCharArray()) {
            if (!node.containsChar(curr)) {
                node.setChar(curr);
            }
            node = node.getChar(curr);
        }
        node.setEnd();
    }

    public boolean search(String word) {
        Trie node = root;
        for (char curr : word.toCharArray()) {
            if (!node.containsChar(curr)) {
                return false;
            }
            node = node.getChar(curr);
        }
        return node.isEnd();
    }

    public boolean startsWith(String prefix) {
        Trie node = root;
        for (char curr : prefix.toCharArray()) {
            if (!node.containsChar(curr)) {
                return false;
            }
            node = node.getChar(curr);
        }
        return true;
    }
}
