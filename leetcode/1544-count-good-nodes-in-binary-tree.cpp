// 1544. Count Good Nodes in Binary Tree
// https://leetcode.com/problems/count-good-nodes-in-binary-tree/
// Difficulty: Medium

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    int goodNodes(TreeNode* root) {
        return solve(root, root->val);
    }

    int solve(TreeNode* root, int mx) {
        int ans = root->val>=mx? 1 : 0;
        if(root->left != nullptr) {
            ans += solve(root->left, max(mx, root->val));
        }
        if(root->right != nullptr) {
            ans += solve(root->right, max(mx, root->val));
        }
        return ans;
    }
};
