// 1620. Check If Array Pairs Are Divisible by k
// https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/
// Difficulty: Medium

class Solution {
public:

    long long mod(int a, int b) {
        return ((a%b)+b)%b;
    }

    bool canArrange(vector<int>& arr, int k) {
        unordered_map<int, int> mp;
        for(int i=0; i<arr.size(); i++) {
            if(mp.find(mod(arr[i],k)) == mp.end())
                mp[mod(arr[i],k)] = 1;
            else
                mp[mod(arr[i],k)]++;
        }
        for(auto me: mp) {
            if(me.second > 0) {
                int fn = me.first;
                int sn = mod(k-fn, k);
                auto it = mp.find(sn);
                if(it == mp.end() || it->second != me.second)
                    return false;
                if(fn == sn && it->second % 2 != 0)
                    return false;
                mp[fn] = 0;
                mp[sn] = 0;
            }
        }
        return true;
    }
};
