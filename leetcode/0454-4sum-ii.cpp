// 454. 4Sum II
// https://leetcode.com/problems/4sum-ii/
// Difficulty: Medium

class Solution {
public:
    int fourSumCount(vector<int>& A, vector<int>& B, vector<int>& C, vector<int>& D) {
        int ans = 0;
        unordered_map<int, int> mp;
        for(auto e1 : A) for(auto e2 : B) mp[e1+e2]++;
        for(auto e1 : C) for(auto e2 : D) {
            auto it = mp.find(-e1-e2);
            if(it != mp.end()) ans += it->second;
        }
        return ans;
    }
};
