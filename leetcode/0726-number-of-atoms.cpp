// 726. Number of Atoms
// https://leetcode.com/problems/number-of-atoms/
// Difficulty: Hard

class Solution {
public:

    string str(char c) {
        return string(1, c);
    }

    string countOfAtoms(string f) {
        vector<pair<string, int>> sform;
        int p1=0;
        while(p1 < f.size()) {
            if(f[p1] == '(') {
                sform.push_back(make_pair(str(f[p1]), 0));
                p1++;
            }
            else if(f[p1] == ')') {
                p1++;
                string scnt = "";
                if(f[p1] >= '0' && f[p1] <= '9') {
                    scnt = str(f[p1]);
                    p1++;
                    while(f[p1] >= '0' && f[p1] <= '9') {
                        scnt += str(f[p1]);
                        p1++;
                    }
                }
                int cnt = (scnt == "") ? 1 : stoi(scnt);
                sform.push_back(make_pair(")", cnt));
            }
            else if(f[p1] >= 'A' && f[p1] <= 'Z') {
                string ele = str(f[p1]);
                p1++;
                while(f[p1] >= 'a' && f[p1] <= 'z') {
                    ele += str(f[p1]);
                    p1++;
                }
                string scnt = "";
                if(f[p1] >= '0' && f[p1] <= '9') {
                    scnt = str(f[p1]);
                    p1++;
                    while(f[p1] >= '0' && f[p1] <= '9') {
                        scnt += str(f[p1]);
                        p1++;
                    }
                }
                int cnt = (scnt == "") ? 1 : stoi(scnt);
                sform.push_back(make_pair(ele, cnt));
            }

        }
        for (int i=0; i<sform.size(); i++) {
            if(sform[i].first == ")") {
                int p2=i-1;
                while(!(sform[p2].first == "(" && sform[p2].second == 0)) {
                    sform[p2].second *=  sform[i].second;
                    p2--;
                }
                sform[p2].second = -1;
            }
        }
        map<string, int> ians;
        for(int i=0; i<sform.size(); i++) {
            if(sform[i].first != "(" && sform[i].first != ")") {
                ians[sform[i].first] += sform[i].second;
            }
        }
        string ans = "";
        for(auto p : ians) {
            ans += p.first;
            if(p.second > 1) ans += to_string(p.second);
        }
        return ans;
    }
};
