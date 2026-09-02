// 1658. Minimum Swaps to Arrange a Binary Grid
// https://leetcode.com/problems/minimum-swaps-to-arrange-a-binary-grid/
// Difficulty: Medium

class Solution {
public:
    int minSwaps(vector<vector<int>>& grid) {
        int tmp, ans = 0;
        int n = grid.size();
        vector<int> arr;
        for(int i=0; i<n; i++) {
            int cnt = 0;
            for(int j=n-1; j>=0; j--, cnt++) {
                if(grid[i][j] == 1) break;
            }
            arr.push_back(cnt);
        }
        for(int i=0; i<n; i++) {
            if(arr[i] < n-i-1) {
                int j = i+1;
                while(j<n && arr[j] < n-i-1) j++;
                if(j == n) return -1;
                while(j>i) {
                    tmp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = tmp;
                    ans++;
                    j--;
                }
            }
        }
        return ans;
    }
};
