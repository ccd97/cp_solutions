// 2276. Groups of Strings
// https://leetcode.com/problems/groups-of-strings/
// Difficulty: Hard

class Solution {
public:

    unordered_set<int> visited;
    unordered_map<int, int> hmap;

    int hash(string s) {
        int h = 0;
        for(int i=0; i<s.size(); i++) {
            h |= 1 << (s[i] - 'a');
        }
        return h;
    }

    int dfs(int h) {
        auto it = hmap.find(h);
        if(it == hmap.end() || visited.find(h) != visited.end()) {
            return 0;
        }
        visited.insert(h);
        int ans = it->second;
        for(int i=0; i<26; i++) {
            ans += dfs(h ^ (1<<i));
            for(int j=i+1; j<26; j++) {
                if(((h >> i)&1) != ((h >> j)&1)) {
                    ans += dfs(h ^ (1<<i) ^ (1<<j));
                }
            }
        }
        return ans;
    }


    vector<int> groupStrings(vector<string>& words) {
        int n = words.size();

        for(int i=0; i<n; i++) {
            hmap[hash(words[i])]++;
        }
        int ans1 = 0, ans2 = 0;
        for(auto mpe: hmap) {
            int sz = dfs(mpe.first);
            ans2 = max(ans2, sz);
            if(sz > 0) ans1++;
        }
        return vector<int>{ans1, ans2};
    }


};
