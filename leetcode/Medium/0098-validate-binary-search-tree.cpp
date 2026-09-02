// 98. Validate Binary Search Tree
// https://leetcode.com/problems/validate-binary-search-tree/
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

    bool isValid(TreeNode* root, long long lt, long long gt) {
        bool result = true;
        if(root->left == nullptr && root->right == nullptr)
            return true;
        if(root->left != nullptr) {
            result = result && isValid(root->left, root->val, min(gt, (long long) root->val))
                && root->left->val < root->val && root->left->val < lt && root->left->val > gt;
        }
        if(root->right != nullptr) {
            result = result && isValid(root->right, max(lt, (long long) root->val), root->val)
                && root->right->val > root->val && root->right->val < lt && root->right->val > gt;
        }
        return result;
    }

    bool isValidBST(TreeNode* root) {
        return isValid(root, LLONG_MAX, LLONG_MIN);
    }
};
