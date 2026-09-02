// 797. Rabbits in Forest
// https://leetcode.com/problems/rabbits-in-forest/
// Difficulty: Medium

class Solution {
public:
    int numRabbits(vector<int>& answers) {
        unordered_map<int, int> mp;
        int ans = 0;
        for(int a : answers) {
            mp[a]++;
        }
        for(auto me : mp) {
            if(me.first < me.second-1) ans += ceil(1.0 * me.second/(me.first+1)) * (me.first+1);
            else ans += me.first + 1;
        }
        return ans;
    }
};
