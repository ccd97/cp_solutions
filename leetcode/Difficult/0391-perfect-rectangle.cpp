// 391. Perfect Rectangle
// https://leetcode.com/problems/perfect-rectangle/
// Difficulty: Hard

class Solution {
public:
    bool isRectangleCover(vector<vector<int>>& rect) {
        long ta = 0;
        set<pair<int,int>> endpts;
        for(int i=0; i<rect.size(); i++) {
            int x1 = rect[i][0], y1 = rect[i][1];
            int x2 = rect[i][2], y2 = rect[i][3];
            ta += ((long)abs(x1-x2))*((long)abs(y1-y2));
            pair<int, int> p1 = make_pair(x1, y1);
            pair<int, int> p2 = make_pair(x2, y2);
            pair<int, int> p3 = make_pair(x1, y2);
            pair<int, int> p4 = make_pair(x2, y1);

            if(endpts.find(p1) != endpts.end()) endpts.erase(p1);
            else endpts.insert(p1);

            if(endpts.find(p2) != endpts.end()) endpts.erase(p2);
            else endpts.insert(p2);

            if(endpts.find(p3) != endpts.end()) endpts.erase(p3);
            else endpts.insert(p3);

            if(endpts.find(p4) != endpts.end()) endpts.erase(p4);
            else endpts.insert(p4);
        }
        if(endpts.size() != 4) {
            return false;
        }
        else {
            if(areaRect(endpts) != ta) {
                return false;
            }
            else {
                return true;
            }
        }

    }

    long areaRect(set<pair<int,int>> endpts) {
        vector<pair<int, int>> vp(endpts.begin(), endpts.end());
        sort(vp.begin(), vp.end());
        long l = abs(vp[0].second - vp[1].second);
        long b = abs(vp[0].first - vp[2].first);
        return l*b;
    }
};
