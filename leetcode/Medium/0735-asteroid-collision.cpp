// 735. Asteroid Collision
// https://leetcode.com/problems/asteroid-collision/
// Difficulty: Medium

class Solution {
public:
    vector<int> asteroidCollision(vector<int>& asteroids) {
        stack<int> st;
        for(auto a : asteroids) {
            bool destroyed = false;
            if(st.empty()) {
                st.push(a);
                continue;
            }
            while(!st.empty() && st.top() > 0 && a < 0) {
                if(abs(st.top()) < abs(a)) {
                    st.pop();
                    continue;
                }
                else if(st.top() + a == 0) {
                    st.pop();
                }
                destroyed = true;
                break;
            }
            if(!destroyed) {
                st.push(a);
            }

        }
        vector<int> ans;
        while(!st.empty()) {
            ans.push_back(st.top());
            st.pop();
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
