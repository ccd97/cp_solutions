// 236. Lowest Common Ancestor of a Binary Tree
// https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
// Difficulty: Medium

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {

    public boolean dfs(TreeNode root, TreeNode dest, List<TreeNode> path) {
        if(root.val == dest.val) {
            return true;
        }
        if(root.left != null) {
            path.add(root.left);
            if(!dfs(root.left, dest, path)){
                path.remove(path.size()-1);
            }
            else return true;
        }
        if(root.right != null) {
            path.add(root.right);
            if(!dfs(root.right, dest, path)){
                path.remove(path.size()-1);
            }
            else return true;
        }
        return false;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> dfsp1 = new ArrayList<>(List.of(root));
        List<TreeNode> dfsp2 = new ArrayList<>(List.of(root));
        dfs(root, p, dfsp1);
        dfs(root, q, dfsp2);
        int idx = 0;
        while(idx < Math.min(dfsp1.size(), dfsp2.size())
            && dfsp1.get(idx).val == dfsp2.get(idx).val ) idx++;
        return dfsp1.get(idx-1);
    }
}
