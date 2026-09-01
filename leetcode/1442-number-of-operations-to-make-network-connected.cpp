// 1442. Number of Operations to Make Network Connected
// https://leetcode.com/problems/number-of-operations-to-make-network-connected/
// Difficulty: Medium

class Solution {
public:
    int makeConnected(int n, vector<vector<int>>& connections) {
        vector<vector<int>> agph(n);
        vector<bool> visited(n, false);
        for(auto c : connections) {
            agph[c[0]].push_back(c[1]);
            agph[c[1]].push_back(c[0]);
        }
        int ans = 0;
        stack<int> dfs;
        for(int i=0; i<n; i++) {
            if(!visited[i]) {
                dfs.push(i);
                visited[i] = true;
                while(!dfs.empty()) {
                    int tp = dfs.top();
                    dfs.pop();
                    for(auto idx : agph[tp]) {
                        if(!visited[idx]) {
                            dfs.push(idx);
                            visited[idx] = true;
                        }
                    }
                }
                ans++;
            }
        }
        if(connections.size() + 1 < n) return -1;
        else return ans-1;
    }
};
