// 650. 2 Keys Keyboard
// https://leetcode.com/problems/2-keys-keyboard/
// Difficulty: Medium

class Solution {
public:
    int minSteps(int n) {
        if(n == 1)
            return 0;
        int tn = n;
        vector<int> pf;
        for(int i=2; i<=sqrt(tn); i++) {
            while(tn%i==0) {
                tn/=i;
                pf.push_back(i);
            }
        }
        if(tn!=1) pf.push_back(tn);
        return accumulate(pf.begin(), pf.end(), 0);
    }
};
