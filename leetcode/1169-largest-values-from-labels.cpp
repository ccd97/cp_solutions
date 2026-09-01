// 1169. Largest Values From Labels
// https://leetcode.com/problems/largest-values-from-labels/
// Difficulty: Medium

class Solution {
public:
    int largestValsFromLabels(vector<int>& values, vector<int>& labels, int numWanted, int useLimit) {
        priority_queue<pair<int,int>> hp;
        unordered_map<int,int> mp;
        for(int i=0; i<values.size(); i++) {
            hp.push(make_pair(values[i], labels[i]));
            if(mp.find(labels[i]) == mp.end()) mp[labels[i]] = 0;
        }
        int ans = 0;
        while(!hp.empty() && numWanted > 0) {
            auto t = hp.top();
            if(mp[t.second] < useLimit) {
                ans += t.first;
                mp[t.second]++;
                numWanted--;
            }
            hp.pop();
        }
        return ans;
    }
};
