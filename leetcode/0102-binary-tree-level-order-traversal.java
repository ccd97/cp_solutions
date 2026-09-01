// 102. Binary Tree Level Order Traversal
// https://leetcode.com/problems/binary-tree-level-order-traversal/
// Difficulty: Medium

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;
        Queue<Pair<Integer,TreeNode>> queue = new LinkedList<>();
        int currLevel = -1;
        queue.add(new Pair(0, root));
        while(!queue.isEmpty()) {
            var topN = queue.remove();
            if(topN.getValue().left != null)
                queue.add(new Pair(topN.getKey()+1, topN.getValue().left));
            if(topN.getValue().right != null)
                queue.add(new Pair(topN.getKey()+1, topN.getValue().right));
            if(topN.getKey() == currLevel) {
                ans.get(ans.size()-1).add(topN.getValue().val);
            } else {
                ans.add(new ArrayList<>(Arrays.asList(topN.getValue().val)));
                currLevel++;
            }
        }
        return ans;
    }
}
