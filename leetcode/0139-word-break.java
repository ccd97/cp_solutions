// 139. Word Break
// https://leetcode.com/problems/word-break/
// Difficulty: Medium

class Solution {

    HashMap<Pair<Node, Integer>, Boolean> dp = new HashMap<>();

    class Node {
        boolean isLeaf = false;
        HashMap<Character, Node> next;

        Node() {
            next = new HashMap<>();
        }
    }

    Node trie = new Node();

    void add(Node root, String s) {
        Node curr = root;
        for(char c : s.toCharArray()) {
            if(curr.next.containsKey(c)) {
                curr = curr.next.get(c);
            } else {
                Node nnode = new Node();
                curr.next.put(c, nnode);
                curr = nnode;
            }
        }
        curr.isLeaf = true;
    }

    boolean isValid(Node root, String s, int idx) {
        var cpair = new Pair(root, idx);
        if(dp.containsKey(cpair))
            return dp.get(cpair);
        if(idx >= s.length()) return root.isLeaf;
        boolean val = false;
        if(root.next.containsKey(s.charAt(idx))) {
            var next = root.next.get(s.charAt(idx));
            if(next.isLeaf) {
                val = isValid(next, s, idx+1) || isValid(trie, s, idx+1);
            }
            else {
                val = isValid(next, s, idx+1);
            }
        }
        else {
            if(root.isLeaf) {
                val = isValid(trie, s, idx);
            }
        }
        dp.put(cpair, val);
        return val;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        for(var w : wordDict) add(trie, w);
        return isValid(trie, s, 0);
    }
}
