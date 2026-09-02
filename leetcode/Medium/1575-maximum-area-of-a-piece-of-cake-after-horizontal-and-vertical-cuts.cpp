// 1575. Maximum Area of a Piece of Cake After Horizontal and Vertical Cuts
// https://leetcode.com/problems/maximum-area-of-a-piece-of-cake-after-horizontal-and-vertical-cuts/
// Difficulty: Medium

class Solution {
public:
    int maxArea(int h, int w, vector<int>& hc, vector<int>& vc) {
        hc.push_back(0); hc.push_back(h);
        vc.push_back(0); vc.push_back(w);
        sort(hc.begin(), hc.end());
        sort(vc.begin(), vc.end());
        int l = 0, b = 0;
        for(int i=0; i<hc.size()-1; i++) l = max(l, hc[i+1] - hc[i]);
        for(int i=0; i<vc.size()-1; i++) b = max(b, vc[i+1] - vc[i]);
        return ((long long)l*(long long)b)%MOD;
    }
};
