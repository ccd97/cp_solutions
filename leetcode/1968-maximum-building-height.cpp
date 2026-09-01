// 1968. Maximum Building Height
// https://leetcode.com/problems/maximum-building-height/
// Difficulty: Hard

class Solution {
public:
    int maxBuilding(int n, vector<vector<int>>& rs) {
        int ans = 0;
        rs.push_back({1,0});
        sort(rs.begin(), rs.end());
        vector<int> lstele = rs[rs.size()-1];
        if(lstele[0] < n) rs.push_back({n, n+lstele[1]-lstele[0]});
        //for(auto r : rs) cout<<r[0]<<" "<<r[1]<<endl; cout<<endl;
        for(int i=1; i<rs.size()-1; i++) {
            int a = rs[i-1][0], b = rs[i][0], c = rs[i+1][0];
            int p = rs[i-1][1], q = rs[i][1], r = rs[i+1][1];
            int mx1 = p + b - a, mx2 = r + c - b;
            rs[i][1] = min(q, min(mx1, mx2));
        }
        rs[rs.size()-1][1] = min(rs[rs.size()-1][1], rs[rs.size()-2][1] + rs[rs.size()-1][0] - rs[rs.size()-2][0]);
        //for(auto r : rs) cout<<r[0]<<" "<<r[1]<<endl; cout<<endl;
        for(int i=rs.size()-2; i>0; i--) {
            int a = rs[i-1][0], b = rs[i][0], c = rs[i+1][0];
            int p = rs[i-1][1], q = rs[i][1], r = rs[i+1][1];
            int mx1 = p + b - a, mx2 = r + c - b;
            rs[i][1] = min(q, min(mx1, mx2));
        }
        for(int i=0; i< rs.size(); i++) {
            ans = max(ans, rs[i][1]);
        }
        for(int i=0; i< rs.size()-1; i++) {
            int delta = abs(rs[i][0]-rs[i+1][0])-abs(rs[i][1]-rs[i+1][1]);
            //cout<<rs[i][0]<<" "<<rs[i][1]<<" "<<delta<<endl;
            ans = max(ans, (int) ceil(delta/2) + max(rs[i][1], rs[i+1][1]));
        }
        //for(auto r : rs) cout<<r[0]<<" "<<r[1]<<endl; cout<<endl;
        return ans;
    }
};
