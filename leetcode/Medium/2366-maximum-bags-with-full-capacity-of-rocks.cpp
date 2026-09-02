// 2366. Maximum Bags With Full Capacity of Rocks
// https://leetcode.com/problems/maximum-bags-with-full-capacity-of-rocks/
// Difficulty: Medium

class Solution {
public:
    int maximumBags(vector<int>& capacity, vector<int>& rocks, int additionalRocks) {
        priority_queue<int> pq;
        for(int i=0; i<capacity.size(); i++) {
            pq.push(rocks[i]-capacity[i]);
        }
        int ans = 0;
        while(additionalRocks > 0 && !pq.empty()) {
            int tp = pq.top() * -1;
            pq.pop();
            additionalRocks -= tp;
            if(additionalRocks >= 0) ans++;
        }
        return ans;
    }
};
