// 238. Product of Array Except Self
// https://leetcode.com/problems/product-of-array-except-self/
// Difficulty: Medium

class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> result;
        int pre[n+1], pos[n+1];
        pre[0] = 1, pos[n] = 1;
        for(int i=0; i<n; i++)
            pre[i+1] = pre[i] * nums[i];
        for(int i=n-1; i>=0; i--)
            pos[i] = pos[i+1] * nums[i];
        for(int i=0; i<n; i++)
            result.push_back(pre[i] * pos[i+1]);
        return result;
    }
};
