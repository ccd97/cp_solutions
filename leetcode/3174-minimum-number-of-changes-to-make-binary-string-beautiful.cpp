// 3174. Minimum Number of Changes to Make Binary String Beautiful
// https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/
// Difficulty: Medium

class Solution {
public:
    int minChanges(string s) {
        char cr = s[0];
        int ans = 0;
        for(int i=1; i<s.size(); i++) {
            if(s[i] != cr && i % 2 == 1) {
                ans++;
            }
            if(s[i] != cr && i % 2 == 0) {
                cr = s[i];
            }
        }
        return ans;
    }
};
