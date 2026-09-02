// 1007. Numbers With Same Consecutive Differences
// https://leetcode.com/problems/numbers-with-same-consecutive-differences/
// Difficulty: Medium

class Solution {
public:
    unordered_set<string> ans;
    int sn, sk;
    vector<int> numsSameConsecDiff(int n, int k) {
        sn = n; sk = k;
        for(int i=1; i<=9; i++) {
            solve(i, "");
        }
        vector<int> fans;
        for(string ss : ans) {
            fans.push_back(stoi(ss));
        }
        return fans;
    }

    void solve(int ci, string curr) {
        curr += to_string(ci);
        if(curr.length() == sn) {
            ans.insert(curr);
            return;
        }
        if(ci+sk <= 9) solve(ci+sk, curr);
        if(ci-sk >=0 ) solve(ci-sk, curr);
    }
};
