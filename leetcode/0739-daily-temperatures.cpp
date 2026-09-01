// 739. Daily Temperatures
// https://leetcode.com/problems/daily-temperatures/
// Difficulty: Medium

class Solution {
public:
    vector<int> dailyTemperatures(vector<int>& temp) {
        vector<int> ans(temp.size(), 0);
        stack<int> st;
        st.push(0);
        for(int i=1; i<temp.size(); i++) {
            while(!st.empty() && temp[st.top()] < temp[i]) {
                int tp = st.top();
                ans[tp] = i - tp;
                st.pop();
            }
            st.push(i);
        }
        return ans;
    }
};
