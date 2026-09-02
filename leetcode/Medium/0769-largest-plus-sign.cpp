// 769. Largest Plus Sign
// https://leetcode.com/problems/largest-plus-sign/
// Difficulty: Medium

class Solution {
public:
    int orderOfLargestPlusSign(int n, vector<vector<int>>& mines) {
        set<pair<int,int>> st;
        for(auto m: mines)
            st.insert(make_pair(m[0], m[1]));
        vector<vector<int>> ans(n, vector<int>(n, INT_MAX));
        for(int i=0; i<n; i++) {
            int cnt = 0;
            for(int j=0; j<n; j++) {
                if(st.find(make_pair(i,j)) != st.end()) cnt = 0;
                else cnt++;
                ans[i][j] = min(ans[i][j], cnt);
            }
            cnt = 0;
            for(int j=n-1; j>=0; j--) {
                if(st.find(make_pair(i,j)) != st.end()) cnt = 0;
                else cnt++;
                ans[i][j] = min(ans[i][j], cnt);
            }
            cnt = 0;
            for(int j=0; j<n; j++) {
                if(st.find(make_pair(j,i)) != st.end()) cnt = 0;
                else cnt++;
                ans[j][i] = min(ans[j][i], cnt);
            }
            cnt = 0;
            for(int j=n-1; j>=0; j--) {
                if(st.find(make_pair(j,i)) != st.end()) cnt = 0;
                else cnt++;
                ans[j][i] = min(ans[j][i], cnt);
            }
        }
        int ans_int = 0;
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                ans_int = max(ans_int, ans[i][j]);
            }
        }
        return ans_int;
    }
};
