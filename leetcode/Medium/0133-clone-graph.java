// 133. Clone Graph
// https://leetcode.com/problems/clone-graph/
// Difficulty: Medium

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {

    private HashMap<Node, Node> hm = new HashMap<>();

    public Node cloneGraph(Node node) {
        if(node == null) return null;
        Node root = null;
        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        while(!queue.isEmpty()) {
            Node crr = queue.remove();
            if(hm.containsKey(crr)) {
                continue;
            }
            Node nnode = new Node(crr.val);
            hm.put(crr, nnode);
            for(var n : crr.neighbors) {
                queue.add(n);
            }
        }
        for(var e : hm.entrySet()) {
            var oldN  = e.getKey();
            var newN = e.getValue();
            if(newN.val == node.val) root = newN;
            for(var n : oldN.neighbors) {
                newN.neighbors.add(hm.get(n));
            }
        }
        return root;
    }
}
