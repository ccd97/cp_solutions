// 1378. Cells with Odd Values in a Matrix
// https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/
// Difficulty: Easy

class Solution {
public:
    int oddCells(int m, int n, vector<vector<int>>& indices) {
        int c[m], r[n];
        for(int i=0; i<m; i++) c[i] = 0;
        for(int i=0; i<n; i++) r[i] = 0;
        for(auto idx : indices) {
            c[idx[0]]++;
            r[idx[1]]++;
        }
        int ce = 0, co = 0, re = 0, ro = 0;
        for(int i=0; i<m; i++) c[i]%2 == 0 ? ce++ : co++;
        for(int i=0; i<n; i++) r[i]%2 == 0 ? re++ : ro++;
        return ce*ro + co*re;
    }
};
