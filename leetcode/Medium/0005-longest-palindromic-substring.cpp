// 5. Longest Palindromic Substring
// https://leetcode.com/problems/longest-palindromic-substring/
// Difficulty: Medium

class Solution {
public:
    string longestPalindrome(string s) {
        if(s.size() == 1) return s;
        if(s.size() == 2 && s[0] == s[1]) return s;
        int fp1 = 0, fp2 = 0, mx = 1;
        for(int i=1; i<s.size()-1; i++) {
            int p1 = i-1, p2 = i+1;
            while(p1 >= 0 && p2 <s.size() && s[p1] == s[p2]) {
                p1--; p2++;
            }
            if(mx < p2 - p1 - 1) {
                fp1 = p1+1;
                fp2 = p2-1;
                mx = p2 - p1 - 1;
            }
            p1 = i, p2 = i+1;
            while(p1 >= 0 && p2 <s.size() && s[p1] == s[p2]) {
                p1--; p2++;
            }
            if(mx < p2 - p1 - 1) {
                fp1 = p1+1;
                fp2 = p2-1;
                mx = p2 - p1 - 1;
            }
            p1 = i-1, p2 = i;
            while(p1 >= 0 && p2 <s.size() && s[p1] == s[p2]) {
                p1--; p2++;
            }
            if(mx < p2 - p1 - 1) {
                fp1 = p1+1;
                fp2 = p2-1;
                mx = p2 - p1 - 1;
            }
        }
        string ans = "";
        for(int i=fp1; i<=fp2; i++) {
            ans += s[i];
        }
        return ans;
    }
};
