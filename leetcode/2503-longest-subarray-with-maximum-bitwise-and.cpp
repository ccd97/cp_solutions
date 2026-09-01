// 2503. Longest Subarray With Maximum Bitwise AND
// https://leetcode.com/problems/longest-subarray-with-maximum-bitwise-and/
// Difficulty: Medium

class Solution {
public:
    int longestSubarray(vector<int>& nums) {
        vector<pair<int, int>> vp;
        int ansv = 0, ans = 0;
        for(auto n : nums) {
            if(vp.size() == 0 || vp.back().first != n) {
                vp.emplace_back(make_pair(n,1));
            }
            else {
                vp.back().second++;
            }
        }
        for(auto p : vp) {
            if(p.first > ansv) {
                ansv = p.first;
                ans = p.second;
            }
            if(p.first == ansv) {
                ans = max(ans, p.second);
            }
        }
        return ans;
    }
};
