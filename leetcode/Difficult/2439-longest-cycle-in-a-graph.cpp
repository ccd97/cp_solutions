// 2439. Longest Cycle in a Graph
// https://leetcode.com/problems/longest-cycle-in-a-graph/
// Difficulty: Hard

class Solution {
public:
    bool visited[100005] = {false};
    int lvl[100005] = {-1};
    int ans;
    int longestCycle(vector<int>& e) {
        ans  = -1;
        for(int i=0; i<e.size(); i++) {
            if(!visited[i]) {
                memset(lvl, -1, sizeof(int)*e.size());
                int array[100] = {-1};
                dfs(e, i, 0);
            }
        }
        if(ans < 1) return -1;
        return ans+1;
    }

    void dfs(vector<int>& e, int curr, int dis) {
        if(curr<0 || e[curr]<0) {
            visited[curr] = true;
            return;
        }
        if(visited[curr]) {
            return;
        }
        visited[curr] = true;
        if(lvl[e[curr]] != -1) {
            ans = max(ans, dis - lvl[e[curr]]);
        }
        lvl[curr] = dis;
        dfs(e, e[curr], dis+1);
    }
};
