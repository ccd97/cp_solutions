// 1988. Minimize Maximum Pair Sum in Array
// https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/
// Difficulty: Medium

class Solution {
public:
    int minPairSum(vector<int>& nums) {
        sort(nums.begin(), nums.end());
        int result = 0, sz = nums.size();
        for(int i=0; i<sz/2; i++){
            result = max(result, nums[i] + nums[nums.size()-1-i]);
        }
        return result;
    }
};
