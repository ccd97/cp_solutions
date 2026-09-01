// 1021. Distribute Coins in Binary Tree
// https://leetcode.com/problems/distribute-coins-in-binary-tree/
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

    int ans = 0;

    int[] dfs(TreeNode curr) {
        int nn = 1;
        int nc = curr.val;
        if(curr.left != null){
            var dfsl = dfs(curr.left);
            nn += dfsl[0];
            nc += dfsl[1];
        }
        if(curr.right != null){
            var dfsr = dfs(curr.right);
            nn += dfsr[0];
            nc += dfsr[1];
        }
        ans += Math.abs(nn-nc);
        return new int[]{nn, nc};
    }

    public int distributeCoins(TreeNode root) {
        dfs(root);
        return ans;
    }
}
