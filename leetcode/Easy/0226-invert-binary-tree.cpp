// 226. Invert Binary Tree
// https://leetcode.com/problems/invert-binary-tree/
// Difficulty: Easy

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
    TreeNode* invertTree(TreeNode* root) {
        if(root == nullptr || (root->left == nullptr && root->right == nullptr))
            return root;
        TreeNode *tmpNode = root->left;
        root->left = root->right;
        root->right = tmpNode;
        if(root->left != nullptr) invertTree(root->left);
        if(root->right != nullptr) invertTree(root->right);
        return root;
    }
};
