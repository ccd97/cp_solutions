// 113. Path Sum II
// https://leetcode.com/problems/path-sum-ii/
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

    List<List<Integer>> ans = new ArrayList<>();

    public void dfs(TreeNode root, int targetSum, List<Integer> path) {
        if(root == null) return;
        path.add(root.val);
        targetSum -= root.val;
        if(targetSum == 0 && root.left == null && root.right == null) {
            ans.add(new ArrayList<>(path));
            return;
        }
        if(root.left != null) {
            dfs(root.left, targetSum, path);
            path.remove(path.size()-1);
        }
        if(root.right != null) {
            dfs(root.right, targetSum, path);
            path.remove(path.size()-1);
        }
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        dfs(root, targetSum, new ArrayList<>());
        return ans;
    }
}
