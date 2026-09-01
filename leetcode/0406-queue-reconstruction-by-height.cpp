// 406. Queue Reconstruction by Height
// https://leetcode.com/problems/queue-reconstruction-by-height/
// Difficulty: Medium

class Solution {
public:
    vector<vector<int>> reconstructQueue(vector<vector<int>>& people) {
        vector<vector<int>> result(people.size(), vector<int> (2));
        struct ppl {
            int h, k, ck;
        };
        vector<ppl> p(people.size());
        for(int i=0; i<people.size(); i++) {
            p[i].h = people[i][0];
            p[i].k = people[i][1];
            p[i].ck = people[i][1];
        }
        sort(p.begin(), p.end(), [](ppl &p1, ppl &p2) {
            if(p1.h == p2.h) return p1.k > p2.k;
            return p1.h < p2.h;
        });
        for(int i=0; i<people.size(); i++) {
            //cout<<"i = "<<i<<endl;
            for(int j=0; j<people.size(); j++) {
                //cout<<"j = "<<j<<endl;
                //cout<<p[j].h<<" "<<p[j].k<<" "<<p[j].ck<<endl;
                if(p[j].ck < 0) continue;
                if(p[j].ck == 0) {
                    result[i][0] = p[j].h;
                    result[i][1] = p[j].k;
                    p[j].ck--;
                    break;
                }
                if(p[j].ck > 0) p[j].ck--;
            }
        }
        return result;
    }
};
