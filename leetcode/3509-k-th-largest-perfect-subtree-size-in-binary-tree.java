// 3509. K-th Largest Perfect Subtree Size in Binary Tree
// https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/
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

    List<Integer> sz = new ArrayList<>();

    int dfs(TreeNode node) {
        if(node.left == null && node.right == null) {
            sz.add(-1);
            return 1;
        }

        int left = node.left != null ? dfs(node.left) : 0;
        int right = node.right != null ? dfs(node.right) : 0;

        if(left != 0 && right != 0 && left == right) {
            sz.add(-left - right - 1);
            return left + right + 1;
        }
        else return 0;

    }

    public int kthLargestPerfectSubtree(TreeNode root, int k) {
        dfs(root);
        sz.sort(null);
        for(int i=0; i<sz.size(); i++) System.out.println(sz.get(i));
        return sz.size() > k-1 ? -1*sz.get(k-1) : -1;
    }
}
