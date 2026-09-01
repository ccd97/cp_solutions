// 623. Add One Row to Tree
// https://leetcode.com/problems/add-one-row-to-tree/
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

    int val, depth;

    void dfs(TreeNode curr, TreeNode parent, boolean lft, int currDepth) {
        if(currDepth == depth) {
            TreeNode nn = new TreeNode(val);
            if(lft) {
                nn.left = curr;
                parent.left = nn;
            }
            else {
                nn.right = curr;
                parent.right = nn;
            }
            return;
        }
        if(curr == null) return;
        dfs(curr.left, curr, true, currDepth+1);
        dfs(curr.right, curr, false, currDepth+1);
    }

    public TreeNode addOneRow(TreeNode root, int _val, int _depth) {
        val = _val;
        depth = _depth-1;
        if(depth == 0) {
            TreeNode nn = new TreeNode(val);
            nn.left = root;
            return nn;
        }
        dfs(root, null, true, 0);
        return root;
    }
}
