// 2401. Count Asterisks
// https://leetcode.com/problems/count-asterisks/
// Difficulty: Easy

class Solution {
public:
    int countAsterisks(string s) {
        int cntb = 0;
        int ans = 0;
        for(char ch : s) {
            if(ch == '|') cntb++;
            if(ch == '*' && cntb % 2 == 0) ans++;
        }
        return ans;
    }
};
