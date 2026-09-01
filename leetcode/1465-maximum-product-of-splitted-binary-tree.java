// 1465. Maximum Product of Splitted Binary Tree
// https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/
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

    HashMap<TreeNode,Long> sumMap = new HashMap<>();
    long maxVal = 0, totalSum = 0;

    long dfs1(TreeNode root) {
        if(root == null) return 0;
        long sm = root.val + dfs1(root.left) + dfs1(root.right);
        sumMap.put(root, sm);
        return sm;
    }

    void dfs2(TreeNode root) {
        if(root == null) return;
        var rootSum = sumMap.get(root);
        maxVal = Math.max(maxVal, rootSum * (totalSum-rootSum));
        dfs2(root.left);
        dfs2(root.right);
    }

    public int maxProduct(TreeNode root) {
        dfs1(root);
        totalSum = sumMap.get(root);
        dfs2(root);
        return (int) (maxVal % 1000000007);
    }
}
