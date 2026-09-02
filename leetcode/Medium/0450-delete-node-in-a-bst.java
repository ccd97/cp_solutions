// 450. Delete Node in a BST
// https://leetcode.com/problems/delete-node-in-a-bst/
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
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode parent = null;
        TreeNode node = root;
        while(node != null && node.val != key) {
            parent = node;
            if(key > node.val) node = node.right;
            else node = node.left;
        }
        if(node == null) return root;
        else if(node.left == null || node.right == null) {
            TreeNode child = (node.left != null) ? node.left : node.right;
            if(parent == null) return child;
            if (parent.left == node) parent.left = child;
            else parent.right = child;
        }
        else {
            TreeNode smlRight = node.right;
            while(smlRight.left != null) {
                smlRight = smlRight.left;
            }
            node.val = smlRight.val;
            node.right = deleteNode(node.right, smlRight.val);
        }
        return root;
    }
}
