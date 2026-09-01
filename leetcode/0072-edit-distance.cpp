// 72. Edit Distance
// https://leetcode.com/problems/edit-distance/
// Difficulty: Medium

class Solution {
public:

    int dp[501][501];

    int solve(string w1, string w2, int p1, int p2) {
        if(p1==w1.size() && p2!=w2.size())
            return w2.length()-p2;
        if(p1!=w1.size() && p2==w2.size())
            return w1.length()-p1;
        if(p1==w1.size() && p2==w2.size())
            return 0;
        if(dp[p1][p2] != -1)
            return dp[p1][p2];
        if(w1[p1] == w2[p2]) {
            int ans = min(1+solve(w1, w2, p1+1, p2), min(solve(w1, w2, p1+1, p2+1), 1+solve(w1, w2, p1, p2+1)));
            dp[p1][p2] = ans;
        }
        else {
            int ans = min(1+solve(w1, w2, p1+1, p2), min(1+solve(w1, w2, p1+1, p2+1), 1+solve(w1, w2, p1, p2+1)));
            dp[p1][p2] = ans;
        }
        return dp[p1][p2];
    }

    int minDistance(string word1, string word2) {
        for(int i=0; i<501; i++) {
            for(int j=0; j<501; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(word1, word2,0, 0);
    }
};
