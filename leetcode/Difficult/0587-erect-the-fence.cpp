// 587. Erect the Fence
// https://leetcode.com/problems/erect-the-fence/
// Difficulty: Hard

class Solution {
public:
    int orientation(pair<int, int> p1, pair<int, int> p2, pair<int, int> p3) {
        double p2p1x = p1.first - p2.first;
        double p2p1y = p1.second - p2.second;
        double p3p1y = p1.second - p3.second;
        double p3p1x = p1.first - p3.first;
        double orient = p3p1y * p2p1x - p2p1y * p3p1x;
        if(orient == 0) return 0;
        else if(orient > 0) return 1;
        else return 2;
    }

    double dist(pair<int, int> A, pair<int, int> B) {
        int dx = B.first - A.first;
        int dy = B.second - A.second;
        return sqrt(dx * dx + dy * dy);
    }

    vector<vector<int>> outerTrees(vector<vector<int>>& trees) {
        int n = trees.size();
        if (n <= 3)
            return trees;
        set<pair<int, int>> ians, coll;
        sort(trees.begin(), trees.end());
        pair<int,int> p1 = make_pair(trees[0][0], trees[0][1]);
        auto sp = p1;
        do {
            ians.insert(p1);
            pair<int, int> p2 = make_pair(trees[0][0], trees[0][1]);;
            for(int i=0; i<n; i++) {
                pair<int, int> p3 = make_pair(trees[i][0], trees[i][1]);
                if(p3 == p1) continue;
                auto ori = orientation(p1, p2, p3);
                if(ori == 1 || p1 == p2) {
                    p2 = p3;
                    coll.clear();
                }
                else if(ori == 0) {
                    if(dist(p1, p2) < dist(p1,p3)) {
                        coll.insert(p2);
                        p2 = p3;
                    }
                    else {
                        coll.insert(p3);
                    }
                }
            }
            ians.insert(coll.begin(), coll.end());
            p1 = p2;
        } while(p1 != sp && ians.size() < n);
        vector<vector<int>> ans;
        for (auto p : ians) {
            ans.emplace_back(vector<int>{p.first, p.second});
        }
        return ans;
    }
};
