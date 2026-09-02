// 2664. Maximize Greatness of an Array
// https://leetcode.com/problems/maximize-greatness-of-an-array/
// Difficulty: Medium

class Solution {
public:
    int maximizeGreatness(vector<int>& nums) {
        sort(nums.begin(), nums.end());
        int i=0, j=0;
        int ans = 0;
        while(j < nums.size()) {
            if(nums[i] < nums[j]) {
                i++;
                ans++;
            }
            j++;
        }
        return ans;
    }
};
