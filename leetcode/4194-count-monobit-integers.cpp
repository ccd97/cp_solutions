// 4194. Count Monobit Integers
// https://leetcode.com/problems/count-monobit-integers/
// Difficulty: Easy

class Solution {
public:
    int countMonobit(int n) {
        if(n == 0) return 1;
        int l2 = 0, tn = n;
        while(tn > 0) {
            tn >>= 1;
            l2++;
        }
        if(n == (1<<l2)-1) return l2+1;
        else return l2;
    }
};
