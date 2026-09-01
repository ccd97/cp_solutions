// 208. Implement Trie (Prefix Tree)
// https://leetcode.com/problems/implement-trie-prefix-tree/
// Difficulty: Medium

class Node {
    HashMap<Character, Node> next;
    boolean isLeaf = false;

    Node() {
        this.next = new HashMap<>();
    }
}

class Trie {

    private Node root;

    public Trie() {
        root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for(char c : word.toCharArray()) {
            if(!curr.next.containsKey(c)) {
                Node nnode = new Node();
                curr.next.put(c, nnode);
                curr = nnode;
            }
            else {
                curr = curr.next.get(c);
            }
        }
        curr.isLeaf = true;
    }

    public boolean search(String word) {
        Node curr = root;
        for(char c : word.toCharArray()) {
            if(!curr.next.containsKey(c)) {
                return false;
            }
            else {
                curr = curr.next.get(c);
            }
        }
        return curr.isLeaf;
    }

    public boolean startsWith(String prefix) {
        Node curr = root;
        for(char c : prefix.toCharArray()) {
            if(!curr.next.containsKey(c)) {
                return false;
            }
            else {
                curr = curr.next.get(c);
            }
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
