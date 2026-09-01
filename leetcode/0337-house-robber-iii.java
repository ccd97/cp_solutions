// 337. House Robber III
// https://leetcode.com/problems/house-robber-iii/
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

    HashMap<String, Integer> dp = new HashMap<>();

    int solve(TreeNode root, boolean prev) {
        if(root == null) return 0;
        String hash = root.toString() + "#" + prev;

        if(dp.containsKey(hash)) return dp.get(hash);
        // op1
        int result = solve(root.left, false) + solve(root.right, false);
        // op2
        if(prev == false)
            result = Math.max(result, root.val + solve(root.left, true) + solve(root.right, true));

        dp.put(hash, result);
        return result;
    }

    public int rob(TreeNode root) {
        return solve(root, false);
    }
}
