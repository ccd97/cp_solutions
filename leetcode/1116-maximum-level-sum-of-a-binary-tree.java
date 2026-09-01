// 1116. Maximum Level Sum of a Binary Tree
// https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/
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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        long ch = 0, mh = 0, cs = 0, ms = Long.MIN_VALUE;
        while(!queue.isEmpty()) {
            ch++;
            cs = 0;
            int qs = queue.size();
            for(int i=0; i<qs; i++) {
                var qe = queue.poll();
                cs+=qe.val;
                if(qe.left != null) queue.add(qe.left);
                if(qe.right != null) queue.add(qe.right);
            }
            if(cs > ms) {
                ms = cs;
                mh = ch;
            }
        }
        return (int)mh;
    }
}
